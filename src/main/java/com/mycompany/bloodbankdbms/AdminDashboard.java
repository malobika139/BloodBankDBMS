
package com.mycompany.bloodbankdbms;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class AdminDashboard extends JFrame {

    JPanel sidebar, mainPanel, headerPanel;
    JLabel donorCount, donationCount, pendingCount, availableCount;

    Color cream = new Color(245, 239, 228);
    Color maroon = new Color(92, 20, 20);
    Color darkMaroon = new Color(65, 12, 12);
    Color gold = new Color(190, 150, 85);
    Color white = new Color(255, 252, 245);

    public AdminDashboard() {

        setTitle("ADMIN DASHBOARD");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(cream);

        headerPanel = new JPanel();
        headerPanel.setBounds(0, 0, 900, 40);
        headerPanel.setBackground(maroon);
        headerPanel.setLayout(null);
        add(headerPanel);

        JLabel heading = new JLabel("BLOOD BANK MANAGEMENT SYSTEM");
        heading.setBounds(20, 8, 350, 25);
        heading.setFont(new Font("Arial", Font.BOLD, 16));
        heading.setForeground(Color.WHITE);
        headerPanel.add(heading);

        JLabel adminLabel = new JLabel("ADMIN PANEL");
        adminLabel.setBounds(730, 8, 150, 25);
        adminLabel.setFont(new Font("Arial", Font.BOLD, 14));
        adminLabel.setForeground(new Color(245, 215, 160));
        headerPanel.add(adminLabel);

        sidebar = new JPanel();
        sidebar.setBounds(0, 40, 170, 520);
        sidebar.setBackground(darkMaroon);
        sidebar.setLayout(null);
        add(sidebar);

        JLabel menuTitle = new JLabel("ADMIN MENU");
        menuTitle.setBounds(20, 15, 140, 25);
        menuTitle.setFont(new Font("Arial", Font.BOLD, 16));
        menuTitle.setForeground(new Color(245, 215, 160));
        sidebar.add(menuTitle);

        addMenuButton("Overview", 55, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                loadDashboardData();
            }
        });

        addMenuButton("Manage Donors", 100, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new ManageDonors().setVisible(true);
            }
        });

        addMenuButton("Manage Users", 145, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new ManageUsers().setVisible(true);
            }
        });

        addMenuButton("Donation Records", 190, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new DonationRecords().setVisible(true);
            }
        });

        addMenuButton("Blood Stock", 235, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new BloodStock().setVisible(true);
            }
        });

        addMenuButton("Blood Requests", 280, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new BloodRequests().setVisible(true);
            }
        });

        addMenuButton("Reports", 325, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new Reports().setVisible(true);
            }
        });

        addMenuButton("Logout", 370, new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                int choice = JOptionPane.showConfirmDialog(
                        AdminDashboard.this,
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

        mainPanel = new JPanel();
        mainPanel.setBounds(170, 40, 730, 520);
        mainPanel.setBackground(cream);
        mainPanel.setLayout(null);
        add(mainPanel);

        JLabel welcome = new JLabel("Welcome, Administrator!");
        welcome.setBounds(30, 25, 500, 40);
        welcome.setFont(new Font("Arial", Font.BOLD, 25));
        welcome.setForeground(maroon);
        mainPanel.add(welcome);

        JLabel subtitle = new JLabel(
                "Manage your blood bank system from one place."
        );
        subtitle.setBounds(32, 68, 550, 25);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(new Color(100, 85, 70));
        mainPanel.add(subtitle);

        addDashboardCard(
                "TOTAL DONORS", 30, 125,
                donorCount = new JLabel("0")
        );

        addDashboardCard(
                "DONATION RECORDS", 355, 125,
                donationCount = new JLabel("0")
        );

        addDashboardCard(
                "PENDING DONATIONS", 30, 285,
                pendingCount = new JLabel("0")
        );

        addDashboardCard(
                "AVAILABLE DONORS", 355, 285,
                availableCount = new JLabel("0")
        );

        JLabel footer = new JLabel("BLOOD BANK MANAGEMENT SYSTEM");
        footer.setBounds(140, 465, 400, 25);
        footer.setFont(new Font("Arial", Font.BOLD, 12));
        footer.setForeground(maroon);
        mainPanel.add(footer);

        loadDashboardData();

        setVisible(true);
    }

    public void addMenuButton(
            String name, int y, ActionListener action
    ) {

        JButton button = new JButton(name);

        button.setBounds(15, y, 140, 38);
        button.setBackground(darkMaroon);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder());
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addActionListener(action);
        sidebar.add(button);
    }

    public void addDashboardCard(
            String title, int x, int y, JLabel value
    ) {

        JPanel card = new JPanel();
        card.setBounds(x, y, 290, 125);
        card.setBackground(white);
        card.setLayout(null);
        card.setBorder(BorderFactory.createLineBorder(gold, 2));
        mainPanel.add(card);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setBounds(20, 15, 250, 25);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        titleLabel.setForeground(maroon);
        card.add(titleLabel);

        value.setBounds(20, 50, 250, 55);
        value.setFont(new Font("Arial", Font.BOLD, 32));
        value.setForeground(gold);
        card.add(value);
    }

    public void loadDashboardData() {

        try {

            Connection con = DBConnection.getConnection();

            if (con == null) {
                JOptionPane.showMessageDialog(
                        this, "Database connection failed!"
                );
                return;
            }

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                    "SELECT COUNT(*) FROM Donor"
            );

            if (rs.next()) {
                donorCount.setText(rs.getString(1));
            }
            rs.close();

            rs = st.executeQuery(
                    "SELECT COUNT(*) FROM DonationHistory"
            );

            if (rs.next()) {
                donationCount.setText(rs.getString(1));
            }
            rs.close();

            rs = st.executeQuery(
                    "SELECT COUNT(*) FROM DonationHistory WHERE Status='Pending'"
            );

            if (rs.next()) {
                pendingCount.setText(rs.getString(1));
            }
            rs.close();

            rs = st.executeQuery(
                    "SELECT COUNT(*) FROM Donor WHERE Availability=1"
            );

            if (rs.next()) {
                availableCount.setText(rs.getString(1));
            }
            rs.close();

            st.close();
            con.close();

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    public void showMessage(String message) {

        JOptionPane.showMessageDialog(
                this,
                message + " functionality will be added next."
        );
    }
}
