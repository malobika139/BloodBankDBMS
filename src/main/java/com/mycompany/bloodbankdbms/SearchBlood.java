
package com.mycompany.bloodbankdbms;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SearchBlood extends JFrame {

    int userId;

    JPanel headerPanel;
    JPanel menuPanel;
    JPanel mainPanel;

    JLabel headerLabel;
    JLabel menuLabel;
    JLabel titleLabel;
    JLabel bloodGroupLabel;

    JButton homeButton;
    JButton searchMenuButton;
    JButton requestButton;
    JButton myRequestsButton;
    JButton profileButton;
    JButton logoutButton;

    JComboBox<String> bloodGroupBox;

    JButton searchButton;
    JButton backButton;

    JTable bloodTable;

    DefaultTableModel model;

    Cursor cursor;

    SearchBlood() {
        this(-1);
    }

    SearchBlood(int userId) {

        this.userId = userId;

        setTitle("BLOOD BANK MANAGEMENT SYSTEM");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        cursor = new Cursor(Cursor.HAND_CURSOR);

        headerPanel = new JPanel();
        headerPanel.setBounds(0, 0, 900, 40);
        headerPanel.setBackground(new Color(128, 0, 0));
        headerPanel.setLayout(null);

        headerLabel = new JLabel("BLOOD BANK MANAGEMENT SYSTEM");
        headerLabel.setForeground(Color.WHITE);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 16));
        headerLabel.setBounds(20, 8, 400, 25);
        headerPanel.add(headerLabel);

        add(headerPanel);

        menuPanel = new JPanel();
        menuPanel.setBounds(0, 40, 170, 520);
        menuPanel.setBackground(new Color(120, 0, 0));
        menuPanel.setLayout(null);

        add(menuPanel);

        menuLabel = new JLabel("USER MENU");
        menuLabel.setForeground(Color.WHITE);
        menuLabel.setFont(new Font("Arial", Font.BOLD, 18));
        menuLabel.setBounds(35, 20, 120, 30);
        menuPanel.add(menuLabel);

        homeButton = createMenuButton("Home", 65);
        searchMenuButton = createMenuButton("Search Blood", 115);
        requestButton = createMenuButton("Request Blood", 165);
        myRequestsButton = createMenuButton("My Requests", 215);
        profileButton = createMenuButton("My Profile", 265);
        logoutButton = createMenuButton("Logout", 340);

        menuPanel.add(homeButton);
        menuPanel.add(searchMenuButton);
        menuPanel.add(requestButton);
        menuPanel.add(myRequestsButton);
        menuPanel.add(profileButton);
        menuPanel.add(logoutButton);

        mainPanel = new JPanel();
        mainPanel.setBounds(170, 40, 730, 520);
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setLayout(null);

        add(mainPanel);

        titleLabel = new JLabel("SEARCH AVAILABLE BLOOD");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 25));
        titleLabel.setForeground(new Color(150, 0, 0));
        titleLabel.setBounds(170, 35, 400, 40);
        mainPanel.add(titleLabel);

        bloodGroupLabel = new JLabel("Select Blood Group:");
        bloodGroupLabel.setFont(new Font("Arial", Font.BOLD, 16));
        bloodGroupLabel.setBounds(45, 110, 180, 35);
        mainPanel.add(bloodGroupLabel);

        String groups[] = {
            "All", "A+", "A-", "B+", "B-",
            "AB+", "AB-", "O+", "O-"
        };

        bloodGroupBox = new JComboBox<>(groups);
        bloodGroupBox.setBounds(225, 110, 180, 35);
        mainPanel.add(bloodGroupBox);

        searchButton = new JButton("Search");
        searchButton.setBounds(425, 110, 120, 35);
        searchButton.setBackground(new Color(180, 0, 0));
        searchButton.setForeground(Color.WHITE);
        searchButton.setFont(new Font("Arial", Font.BOLD, 14));
        searchButton.setFocusPainted(false);
        searchButton.setCursor(cursor);
        mainPanel.add(searchButton);

        model = new DefaultTableModel();

        model.addColumn("Blood Group");
        model.addColumn("Units Available");
        model.addColumn("Available Donors");
        model.addColumn("Last Updated");

        bloodTable = new JTable(model);
        bloodTable.setRowHeight(30);
        bloodTable.setFont(new Font("Arial", Font.PLAIN, 13));
        bloodTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        JScrollPane scrollPane = new JScrollPane(bloodTable);
        scrollPane.setBounds(20, 180, 690, 280);
        mainPanel.add(scrollPane);

        backButton = new JButton("Back");
        backButton.setBounds(305, 475, 120, 35);
        backButton.setBackground(new Color(180, 0, 0));
        backButton.setForeground(Color.WHITE);
        backButton.setFont(new Font("Arial", Font.BOLD, 14));
        backButton.setFocusPainted(false);
        backButton.setCursor(cursor);
        mainPanel.add(backButton);

        homeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                if (userId > 0) {
                    dispose();
                    new UserDashboard(userId);
                } else {
                    JOptionPane.showMessageDialog(
                            SearchBlood.this,
                            "Please open Search Blood from User Dashboard."
                    );
                }
            }
        });

        searchMenuButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadBloodStock();
            }
        });

        requestButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                if (userId > 0) {
                    dispose();
                    new RequestBlood(userId);
                } else {
                    JOptionPane.showMessageDialog(
                            SearchBlood.this,
                            "Please open Search Blood from User Dashboard."
                    );
                }
            }
        });

        myRequestsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                if (userId > 0) {
                    dispose();
                    new MyRequests(userId);
                } else {
                    JOptionPane.showMessageDialog(
                            SearchBlood.this,
                            "Please open Search Blood from User Dashboard."
                    );
                }
            }
        });

        profileButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                if (userId > 0) {
                    dispose();
                    new MyProfile(userId);
                } else {
                    JOptionPane.showMessageDialog(
                            SearchBlood.this,
                            "Please open Search Blood from User Dashboard."
                    );
                }
            }
        });

        logoutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int choice = JOptionPane.showConfirmDialog(
                        SearchBlood.this,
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

        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadBloodStock();
            }
        });

        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        loadBloodStock();

        setVisible(true);
    }

    public JButton createMenuButton(String text, int y) {

        JButton button = new JButton(text);

        button.setBounds(10, y, 150, 40);
        button.setBackground(new Color(180, 0, 0));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setCursor(cursor);

        return button;
    }

    public void loadBloodStock() {

        model.setRowCount(0);

        String selectedGroup =
                bloodGroupBox.getSelectedItem().toString();

        String sql;

        if (selectedGroup.equals("All")) {

            sql = "SELECT bs.Blood_Group, "
                    + "bs.Units_Available, "
                    + "bs.Last_Updated, "
                    + "COUNT(d.Donor_ID) AS Available_Donors "
                    + "FROM BloodStock bs "
                    + "LEFT JOIN Donor d "
                    + "ON UPPER(TRIM(bs.Blood_Group)) = "
                    + "UPPER(TRIM(d.Blood_Group)) "
                    + "AND (d.Availability = 1 "
                    + "OR (d.Next_Eligible_Date IS NOT NULL "
                    + "AND d.Next_Eligible_Date <= CURRENT_DATE)) "
                    + "GROUP BY bs.Blood_Group, "
                    + "bs.Units_Available, bs.Last_Updated "
                    + "ORDER BY bs.Blood_Group";

        } else {

            sql = "SELECT bs.Blood_Group, "
                    + "bs.Units_Available, "
                    + "bs.Last_Updated, "
                    + "COUNT(d.Donor_ID) AS Available_Donors "
                    + "FROM BloodStock bs "
                    + "LEFT JOIN Donor d "
                    + "ON UPPER(TRIM(bs.Blood_Group)) = "
                    + "UPPER(TRIM(d.Blood_Group)) "
                    + "AND (d.Availability = 1 "
                    + "OR (d.Next_Eligible_Date IS NOT NULL "
                    + "AND d.Next_Eligible_Date <= CURRENT_DATE)) "
                    + "WHERE bs.Blood_Group = ? "
                    + "GROUP BY bs.Blood_Group, "
                    + "bs.Units_Available, bs.Last_Updated";
        }

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                JOptionPane.showMessageDialog(
                        this,
                        "Database connection failed!"
                );
                return;
            }

            try (PreparedStatement pst = con.prepareStatement(sql)) {

                if (!selectedGroup.equals("All")) {
                    pst.setString(1, selectedGroup);
                }

                try (ResultSet rs = pst.executeQuery()) {

                    while (rs.next()) {

                        String group = rs.getString("Blood_Group");
                        int units = rs.getInt("Units_Available");
                        int donors = rs.getInt("Available_Donors");
                        String updated = rs.getString("Last_Updated");

                        model.addRow(new Object[]{
                            group,
                            units,
                            donors,
                            updated
                        });
                    }
                }
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage()
            );
        }
    }
}
