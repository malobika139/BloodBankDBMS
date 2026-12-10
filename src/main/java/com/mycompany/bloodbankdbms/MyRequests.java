package com.mycompany.bloodbankdbms;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MyRequests extends JFrame {

    int userId;

    JPanel headerPanel;
    JPanel menuPanel;
    JPanel mainPanel;

    JLabel headerLabel;
    JLabel menuLabel;
    JLabel titleLabel;

    JButton homeButton;
    JButton searchMenuButton;
    JButton requestButton;
    JButton myRequestsButton;
    JButton profileButton;
    JButton logoutButton;

    JTable requestTable;
    DefaultTableModel tableModel;
    JScrollPane scrollPane;

    Cursor cursor;

    MyRequests(int userId) {

        this.userId = userId;

        setTitle("BLOOD BANK MANAGEMENT SYSTEM");

        setSize(900, 600);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setLayout(null);

        cursor = new Cursor(
                Cursor.HAND_CURSOR
        );

        // Header Panel

        headerPanel = new JPanel();

        headerPanel.setBounds(
                0, 0, 900, 40
        );

        headerPanel.setBackground(
                new Color(128, 0, 0)
        );

        headerPanel.setLayout(null);

        headerLabel = new JLabel(
                "BLOOD BANK MANAGEMENT SYSTEM"
        );

        headerLabel.setForeground(
                Color.WHITE
        );

        headerLabel.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        headerLabel.setBounds(
                20, 8, 400, 25
        );

        headerPanel.add(headerLabel);

        add(headerPanel);

        // Menu Panel

        menuPanel = new JPanel();

        menuPanel.setBounds(
                0, 40, 170, 520
        );

        menuPanel.setBackground(
                new Color(120, 0, 0)
        );

        menuPanel.setLayout(null);

        add(menuPanel);

        menuLabel = new JLabel(
                "USER MENU"
        );

        menuLabel.setForeground(
                Color.WHITE
        );

        menuLabel.setFont(
                new Font("Arial", Font.BOLD, 18)
        );

        menuLabel.setBounds(
                35, 20, 120, 30
        );

        menuPanel.add(menuLabel);

        homeButton = createMenuButton(
                "Home", 65
        );

        searchMenuButton = createMenuButton(
                "Search Blood", 115
        );

        requestButton = createMenuButton(
                "Request Blood", 165
        );

        myRequestsButton = createMenuButton(
                "My Requests", 215
        );

        profileButton = createMenuButton(
                "My Profile", 265
        );

        logoutButton = createMenuButton(
                "Logout", 340
        );

        menuPanel.add(homeButton);

        menuPanel.add(searchMenuButton);

        menuPanel.add(requestButton);

        menuPanel.add(myRequestsButton);

        menuPanel.add(profileButton);

        menuPanel.add(logoutButton);

        // Main Panel

        mainPanel = new JPanel();

        mainPanel.setBounds(
                170, 40, 730, 520
        );

        mainPanel.setBackground(
                Color.WHITE
        );

        mainPanel.setLayout(null);

        add(mainPanel);

        titleLabel = new JLabel(
                "MY BLOOD REQUESTS"
        );

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 23)
        );

        titleLabel.setForeground(
                new Color(150, 0, 0)
        );

        titleLabel.setBounds(
                190, 20, 350, 40
        );

        mainPanel.add(titleLabel);

        // Request Table

        String columns[] = {
            "Request ID",
            "Patient Name",
            "Blood Group",
            "Units",
            "Required Date",
            "Hospital Name",
            "Contact Number",
            "Status"
        };

        tableModel = new DefaultTableModel(
                columns, 0
        ) {

            @Override
            public boolean isCellEditable(
                    int row, int column) {

                return false;
            }
        };

        requestTable = new JTable(tableModel);

        requestTable.setFont(
                new Font("Arial", Font.PLAIN, 11)
        );

        requestTable.setRowHeight(28);

        requestTable.setAutoResizeMode(
                JTable.AUTO_RESIZE_OFF
        );

        requestTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 11)
        );

        requestTable.getTableHeader().setBackground(
                new Color(180, 0, 0)
        );

        requestTable.getTableHeader().setForeground(
                Color.WHITE
        );

        int columnWidths[] = {
            65, 105, 75, 45, 95, 120, 105, 75
        };

        for (int i = 0; i < columnWidths.length; i++) {

            TableColumn column =
                    requestTable.getColumnModel().getColumn(i);

            column.setPreferredWidth(
                    columnWidths[i]
            );
        }

        scrollPane = new JScrollPane(requestTable);

        scrollPane.setBounds(
                15, 100, 700, 300
        );

        mainPanel.add(scrollPane);

        // Refresh Button

        JButton refreshButton = new JButton(
                "Refresh"
        );

        refreshButton.setBounds(
                290, 430, 130, 40
        );

        refreshButton.setBackground(
                new Color(180, 0, 0)
        );

        refreshButton.setForeground(
                Color.WHITE
        );

        refreshButton.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        refreshButton.setFocusPainted(false);

        refreshButton.setCursor(cursor);

        mainPanel.add(refreshButton);

        // Refresh Action

        refreshButton.addActionListener(
                new ActionListener() {

            @Override
            public void actionPerformed(
                    ActionEvent e) {

                loadMyRequests();
            }
        });

        // Home Action

        homeButton.addActionListener(
                new ActionListener() {

            @Override
            public void actionPerformed(
                    ActionEvent e) {

                dispose();

                new UserDashboard(userId).setVisible(true);
            }
        });

        // Search Blood Action

        searchMenuButton.addActionListener(
                new ActionListener() {

            @Override
            public void actionPerformed(
                    ActionEvent e) {

                dispose();

                new SearchBlood(userId);
            }
        });

        // Request Blood Action

        requestButton.addActionListener(
                new ActionListener() {

            @Override
            public void actionPerformed(
                    ActionEvent e) {

                dispose();

                new RequestBlood(userId);
            }
        });

        // My Requests Action

        myRequestsButton.addActionListener(
                new ActionListener() {

            @Override
            public void actionPerformed(
                    ActionEvent e) {

                loadMyRequests();
            }
        });

        // My Profile Action

        profileButton.addActionListener(
                new ActionListener() {

            @Override
            public void actionPerformed(
                    ActionEvent e) {

                dispose();

                new MyProfile(userId);
            }
        });

        // Logout Action

        logoutButton.addActionListener(
                new ActionListener() {

            @Override
            public void actionPerformed(
                    ActionEvent e) {

                int choice = JOptionPane.showConfirmDialog(
                        MyRequests.this,
                        "Are you sure you want to logout?",
                        "Logout",
                        JOptionPane.YES_NO_OPTION
                );

                if (choice == JOptionPane.YES_OPTION) {

                    dispose();

                    new LoginSelection().setVisible(true);
                }
            }
        });

        loadMyRequests();

        setVisible(true);
    }

    public JButton createMenuButton(
            String text, int y) {

        JButton button = new JButton(text);

        button.setBounds(
                10, y, 150, 40
        );

        button.setBackground(
                new Color(180, 0, 0)
        );

        button.setForeground(
                Color.WHITE
        );

        button.setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        button.setFocusPainted(false);

        button.setCursor(cursor);

        return button;
    }

    public void loadMyRequests() {

        tableModel.setRowCount(0);

        String sql =
                "SELECT Request_ID, Patient_Name, Blood_Group, "
                + "Units, Required_Date, Hospital_Name, "
                + "Contact_Number, Status "
                + "FROM BloodRequest "
                + "WHERE User_ID = ? "
                + "ORDER BY Request_ID DESC";

        try {

            Connection con =
                    DBConnection.getConnection();

            if (con == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Database connection failed!"
                );

                return;
            }

            PreparedStatement pst =
                    con.prepareStatement(sql);

            pst.setInt(1, userId);

            ResultSet rs =
                    pst.executeQuery();

            while (rs.next()) {

                Object row[] = {

                    rs.getInt("Request_ID"),

                    rs.getString("Patient_Name"),

                    rs.getString("Blood_Group"),

                    rs.getInt("Units"),

                    rs.getDate("Required_Date"),

                    rs.getString("Hospital_Name"),

                    rs.getString("Contact_Number"),

                    rs.getString("Status")
                };

                tableModel.addRow(row);
            }

            rs.close();

            pst.close();

            con.close();

            if (tableModel.getRowCount() == 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "You have not submitted any blood requests yet."
                );
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage()
            );
        }
    }
}