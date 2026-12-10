
package com.mycompany.bloodbankdbms;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Reports extends JFrame {

    JPanel sidebar, headerPanel, mainPanel, cardPanel, tablePanel;
    JLabel totalDonors, availableDonors, totalDonations,
            pendingDonations, totalRequests, pendingRequests;

    JTable donorTable, stockTable;
    DefaultTableModel donorModel, stockModel;

    Color cream = new Color(245, 239, 228);
    Color maroon = new Color(92, 20, 20);
    Color darkMaroon = new Color(65, 12, 12);
    Color gold = new Color(190, 150, 85);
    Color white = new Color(255, 252, 245);

    Reports() {

        setTitle("ADMIN - REPORTS");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(cream);

        // Header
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

        // Sidebar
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
                dispose();
                new AdminDashboard().setVisible(true);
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
                loadReports();
            }
        });

        addMenuButton("Logout", 370, new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                int choice = JOptionPane.showConfirmDialog(
                        Reports.this,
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

        // Main Panel
        mainPanel = new JPanel();
        mainPanel.setBounds(170, 40, 730, 520);
        mainPanel.setBackground(cream);
        mainPanel.setLayout(null);
        add(mainPanel);

        JLabel reportTitle = new JLabel("Reports & Statistics");
        reportTitle.setBounds(25, 15, 450, 35);
        reportTitle.setFont(new Font("Arial", Font.BOLD, 23));
        reportTitle.setForeground(maroon);
        mainPanel.add(reportTitle);

        JLabel subtitle = new JLabel("Blood Bank Overview and Records");
        subtitle.setBounds(27, 48, 450, 22);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(new Color(100, 85, 70));
        mainPanel.add(subtitle);

        // Report Cards
        cardPanel = new JPanel(new GridLayout(2, 3, 12, 12));
        cardPanel.setBounds(20, 85, 690, 165);
        cardPanel.setBackground(cream);
        mainPanel.add(cardPanel);

        totalDonors = new JLabel("0", SwingConstants.CENTER);
        availableDonors = new JLabel("0", SwingConstants.CENTER);
        totalDonations = new JLabel("0", SwingConstants.CENTER);
        pendingDonations = new JLabel("0", SwingConstants.CENTER);
        totalRequests = new JLabel("0", SwingConstants.CENTER);
        pendingRequests = new JLabel("0", SwingConstants.CENTER);

        addCard("Total Donors", totalDonors);
        addCard("Available Donors", availableDonors);
        addCard("Total Donations", totalDonations);
        addCard("Pending Donations", pendingDonations);
        addCard("Total Blood Requests", totalRequests);
        addCard("Pending Requests", pendingRequests);

        // Tables
        tablePanel = new JPanel(new GridLayout(1, 2, 12, 12));
        tablePanel.setBounds(20, 265, 690, 175);
        tablePanel.setBackground(cream);
        mainPanel.add(tablePanel);

        donorModel = new DefaultTableModel(
                new String[]{"Blood Group", "Donor Count"}, 0
        );

        donorTable = new JTable(donorModel);
        styleTable(donorTable);

        stockModel = new DefaultTableModel(
                new String[]{"Blood Group", "Units Available"}, 0
        );

        stockTable = new JTable(stockModel);
        styleTable(stockTable);

        JPanel donorPanel = createTablePanel(
                "Donors by Blood Group", donorTable
        );

        JPanel stockPanel = createTablePanel(
                "Blood Stock Report", stockTable
        );

        tablePanel.add(donorPanel);
        tablePanel.add(stockPanel);

        // Refresh Button
        JButton refreshButton = new JButton("Refresh Reports");
        refreshButton.setBounds(250, 460, 180, 38);
        refreshButton.setBackground(maroon);
        refreshButton.setForeground(white);
        refreshButton.setFont(new Font("Arial", Font.BOLD, 14));
        refreshButton.setFocusPainted(false);
        refreshButton.setBorder(BorderFactory.createEmptyBorder());
        refreshButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        refreshButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                loadReports();
            }
        });

        mainPanel.add(refreshButton);

        loadReports();
    }

    // Sidebar Buttons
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

    // Report Cards
    void addCard(String heading, JLabel valueLabel) {

        JPanel card = new JPanel(new BorderLayout(5, 5));
        card.setBackground(white);

        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(gold, 2),
                BorderFactory.createEmptyBorder(8, 5, 8, 5)
        ));

        JLabel titleLabel = new JLabel(
                heading, SwingConstants.CENTER
        );

        titleLabel.setFont(new Font("Arial", Font.BOLD, 13));
        titleLabel.setForeground(maroon);

        valueLabel.setFont(new Font("Arial", Font.BOLD, 26));
        valueLabel.setForeground(darkMaroon);

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);

        cardPanel.add(card);
    }

    // Table Panels
    JPanel createTablePanel(String title, JTable table) {

        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBackground(white);
        panel.setBorder(BorderFactory.createLineBorder(gold, 2));

        JLabel heading = new JLabel(
                title, SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 14));
        heading.setForeground(maroon);
        heading.setBorder(
                BorderFactory.createEmptyBorder(7, 5, 7, 5)
        );

        JScrollPane scrollPane = new JScrollPane(table);

        panel.add(heading, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    // Table Style
    void styleTable(JTable table) {

        table.setRowHeight(25);
        table.setFont(new Font("Arial", Font.PLAIN, 12));
        table.setBackground(white);
        table.setForeground(darkMaroon);
        table.setSelectionBackground(maroon);
        table.setSelectionForeground(white);

        table.getTableHeader().setBackground(maroon);
        table.getTableHeader().setForeground(white);
        table.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 12)
        );
    }

    // Load Database Reports
    void loadReports() {

        try (Connection con = DBConnection.getConnection()) {

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                    "SELECT COUNT(*) FROM Donor"
            );

            if (rs.next()) {
                totalDonors.setText(rs.getString(1));
            }
            rs.close();

            rs = st.executeQuery(
                    "SELECT COUNT(*) FROM Donor WHERE Availability = 1"
            );

            if (rs.next()) {
                availableDonors.setText(rs.getString(1));
            }
            rs.close();

            rs = st.executeQuery(
                    "SELECT COUNT(*) FROM DonationHistory"
            );

            if (rs.next()) {
                totalDonations.setText(rs.getString(1));
            }
            rs.close();

            rs = st.executeQuery(
                    "SELECT COUNT(*) FROM DonationHistory WHERE Status = 'Pending'"
            );

            if (rs.next()) {
                pendingDonations.setText(rs.getString(1));
            }
            rs.close();

            rs = st.executeQuery(
                    "SELECT COUNT(*) FROM BloodRequest"
            );

            if (rs.next()) {
                totalRequests.setText(rs.getString(1));
            }
            rs.close();

            rs = st.executeQuery(
                    "SELECT COUNT(*) FROM BloodRequest WHERE Status = 'Pending'"
            );

            if (rs.next()) {
                pendingRequests.setText(rs.getString(1));
            }
            rs.close();

            // Donors by Blood Group
            donorModel.setRowCount(0);

            rs = st.executeQuery(
                    "SELECT Blood_Group, COUNT(*) AS Total "
                    + "FROM Donor GROUP BY Blood_Group "
                    + "ORDER BY Blood_Group"
            );

            while (rs.next()) {
                donorModel.addRow(new Object[]{
                    rs.getString("Blood_Group"),
                    rs.getInt("Total")
                });
            }
            rs.close();

            // Blood Stock
            stockModel.setRowCount(0);

            rs = st.executeQuery(
                    "SELECT Blood_Group, Units_Available "
                    + "FROM BloodStock ORDER BY Blood_Group"
            );

            while (rs.next()) {
                stockModel.addRow(new Object[]{
                    rs.getString("Blood_Group"),
                    rs.getInt("Units_Available")
                });
            }
            rs.close();

            st.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error loading reports: " + e.getMessage()
            );
        }
    }

    public static void main(String[] args) {
        new Reports().setVisible(true);
    }
}
