
package com.mycompany.bloodbankdbms;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import java.awt.Color;
import java.awt.Font;
import java.awt.Cursor;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DonorDonationHistory extends JFrame {

    JPanel headerPanel, menuPanel, mainPanel;

    JLabel titleLabel, menuLabel, heading;

    JButton homeButton, profileButton;
    JButton historyButton, eligibilityButton, logoutButton;

    JTable historyTable;
    DefaultTableModel tableModel;

    Color headerColor = new Color(128, 0, 0);
    Color sidebarColor = new Color(120, 0, 0);
    Color buttonColor = new Color(180, 0, 0);
    Color backgroundColor = new Color(248, 232, 232);

    int donorId;

    public DonorDonationHistory(int donorId) {

        this.donorId = donorId;

        setTitle("Donation History");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        Cursor cursor = new Cursor(Cursor.HAND_CURSOR);

        headerPanel = new JPanel();
        headerPanel.setBounds(0, 0, 900, 40);
        headerPanel.setBackground(headerColor);
        headerPanel.setLayout(null);

        titleLabel = new JLabel("BLOOD BANK MANAGEMENT SYSTEM");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setBounds(20, 8, 350, 25);

        headerPanel.add(titleLabel);
        add(headerPanel);

        menuPanel = new JPanel();
        menuPanel.setBounds(0, 40, 170, 520);
        menuPanel.setBackground(sidebarColor);
        menuPanel.setLayout(null);

        menuLabel = new JLabel("DONOR MENU");
        menuLabel.setForeground(Color.WHITE);
        menuLabel.setFont(new Font("Arial", Font.BOLD, 16));
        menuLabel.setBounds(25, 15, 130, 30);

        menuPanel.add(menuLabel);

        homeButton = new JButton("Home");
        profileButton = new JButton("My Profile");
        historyButton = new JButton("Donation History");
        eligibilityButton = new JButton("Eligibility Check");
        logoutButton = new JButton("Logout");

        JButton buttons[] = {
            homeButton,
            profileButton,
            historyButton,
            eligibilityButton,
            logoutButton
        };

        int y = 65;

        for (JButton b : buttons) {

            b.setBounds(15, y, 140, 38);
            b.setBackground(buttonColor);
            b.setForeground(Color.WHITE);
            b.setFocusPainted(false);
            b.setCursor(cursor);

            menuPanel.add(b);

            y += 55;
        }

        add(menuPanel);

        mainPanel = new JPanel();
        mainPanel.setBounds(170, 40, 730, 520);
        mainPanel.setBackground(backgroundColor);
        mainPanel.setLayout(null);

        add(mainPanel);

        heading = new JLabel("DONATION HISTORY");
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setForeground(headerColor);
        heading.setBounds(35, 20, 350, 40);

        mainPanel.add(heading);

        String columns[] = {
            "Donation ID",
            "Donation Date",
            "Blood Group",
            "Units",
            "Status"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        historyTable = new JTable(tableModel);

        historyTable.setFont(new Font("Arial", Font.PLAIN, 13));
        historyTable.setRowHeight(30);

        historyTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        historyTable.getTableHeader().setBackground(headerColor);
        historyTable.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(historyTable);
        scrollPane.setBounds(30, 85, 670, 350);

        mainPanel.add(scrollPane);

        JButton refreshButton = new JButton("Refresh");
        refreshButton.setBounds(30, 455, 120, 38);
        refreshButton.setBackground(buttonColor);
        refreshButton.setForeground(Color.WHITE);
        refreshButton.setFocusPainted(false);
        refreshButton.setCursor(cursor);

        mainPanel.add(refreshButton);

        loadDonationHistory();

        refreshButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                loadDonationHistory();
            }
        });

        homeButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                dispose();

                new DonorDashboard(donorId);
            }
        });

        profileButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                dispose();

                new DonorMyProfile(donorId);
            }
        });

        historyButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                loadDonationHistory();
            }
        });

        eligibilityButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                dispose();

                new DonorEligibilityCheck(donorId);
            }
        });

        logoutButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                int choice = JOptionPane.showConfirmDialog(
                        DonorDonationHistory.this,
                        "Are you sure you want to logout?",
                        "Logout",
                        JOptionPane.YES_NO_OPTION
                );

                if (choice == JOptionPane.YES_OPTION) {

                    Window windows[] = Window.getWindows();

                    for (Window w : windows) {

                        if (w instanceof DonorDashboard) {
                            w.dispose();
                        }

                        if (w instanceof DonorMyProfile) {
                            w.dispose();
                        }

                        if (w instanceof DonorEligibilityCheck) {
                            w.dispose();
                        }
                    }

                    dispose();

                    new LoginSelection();
                }
            }
        });

        setVisible(true);
    }

    public void loadDonationHistory() {

        tableModel.setRowCount(0);

        Connection con = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {

            con = DBConnection.getConnection();

            String sql = "SELECT dh.Donation_ID, dh.Donation_Date, "
                    + "d.Blood_Group, dh.Units, dh.Status "
                    + "FROM DonationHistory dh "
                    + "JOIN Donor d ON dh.Donor_ID = d.Donor_ID "
                    + "WHERE dh.Donor_ID = ? "
                    + "ORDER BY dh.Donation_Date DESC";

            pst = con.prepareStatement(sql);
            pst.setInt(1, donorId);

            rs = pst.executeQuery();

            while (rs.next()) {

                Object row[] = {
                    rs.getInt("Donation_ID"),
                    rs.getDate("Donation_Date"),
                    rs.getString("Blood_Group"),
                    rs.getInt("Units"),
                    rs.getString("Status")
                };

                tableModel.addRow(row);
            }

            if (tableModel.getRowCount() == 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "No donation history found."
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load donation history: " + e.getMessage()
            );

        } finally {

            try {
                if (rs != null) {
                    rs.close();
                }
            } catch (Exception e) {
            }

            try {
                if (pst != null) {
                    pst.close();
                }
            } catch (Exception e) {
            }

            try {
                if (con != null) {
                    con.close();
                }
            } catch (Exception e) {
            }
        }
    }
}
