
package com.mycompany.bloodbankdbms;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

public class DonationRecords extends JFrame {

    JPanel headerPanel, sidebar, mainPanel, searchPanel, buttonPanel;
    JTable donationTable;
    DefaultTableModel model;
    JTextField searchField;
    JComboBox<String> statusBox;
    TableRowSorter<DefaultTableModel> sorter;

    Color cream = new Color(245, 239, 228);
    Color maroon = new Color(92, 20, 20);
    Color darkMaroon = new Color(65, 12, 12);
    Color gold = new Color(190, 150, 85);
    Color white = new Color(255, 252, 245);

    public DonationRecords() {

        setTitle("Donation Records");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Header
        headerPanel = new JPanel(null);
        headerPanel.setBackground(maroon);
        headerPanel.setPreferredSize(new Dimension(900, 40));

        JLabel heading = new JLabel("BLOOD BANK MANAGEMENT SYSTEM");
        heading.setBounds(20, 8, 350, 25);
        heading.setFont(new Font("Arial", Font.BOLD, 16));
        heading.setForeground(white);
        headerPanel.add(heading);

        JLabel adminLabel = new JLabel("ADMIN PANEL");
        adminLabel.setBounds(730, 8, 150, 25);
        adminLabel.setFont(new Font("Arial", Font.BOLD, 14));
        adminLabel.setForeground(white);
        headerPanel.add(adminLabel);

        add(headerPanel, BorderLayout.NORTH);

        // Sidebar
        sidebar = new JPanel(null);
        sidebar.setPreferredSize(new Dimension(170, 520));
        sidebar.setBackground(darkMaroon);

        JLabel menuTitle = new JLabel("ADMIN MENU");
        menuTitle.setBounds(20, 15, 140, 25);
        menuTitle.setFont(new Font("Arial", Font.BOLD, 16));
        menuTitle.setForeground(gold);
        sidebar.add(menuTitle);

        // Overview
        addMenuButton("Overview", 55, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                goToOverview();
            }
        });

        // Manage Donors
        addMenuButton("Manage Donors", 100, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                new ManageDonors().setVisible(true);
            }
        });

        // Manage Users
        addMenuButton("Manage Users", 145, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                new ManageUsers().setVisible(true);
            }
        });

        // Donation Records
        addMenuButton("Donation Records", 190, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                searchField.setText("");
                sorter.setRowFilter(null);
                loadDonationRecords();
            }
        });

        // Blood Stock
        addMenuButton("Blood Stock", 235, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                new BloodStock().setVisible(true);
            }
        });

        // Blood Requests
        addMenuButton("Blood Requests", 280, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                new BloodRequests().setVisible(true);
            }
        });

        // Reports
        addMenuButton("Reports", 325, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                new Reports().setVisible(true);
            }
        });

        // Logout
        addMenuButton("Logout", 370, new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                int choice = JOptionPane.showConfirmDialog(
                        DonationRecords.this,
                        "Are you sure you want to logout?",
                        "Logout",
                        JOptionPane.YES_NO_OPTION
                );

                if (choice == JOptionPane.YES_OPTION) {

                    for (Window window : Window.getWindows()) {
                        window.dispose();
                    }

                    new LoginSelection().setVisible(true);
                }
            }
        });

        add(sidebar, BorderLayout.WEST);

        // Main Panel
        mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(cream);
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JLabel title = new JLabel("DONATION RECORDS");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(maroon);
        title.setHorizontalAlignment(JLabel.CENTER);

        mainPanel.add(title, BorderLayout.NORTH);

        // Search Panel
        searchPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 8)
        );
        searchPanel.setBackground(cream);

        JLabel searchLabel = new JLabel("Search Records:");
        searchLabel.setFont(new Font("Arial", Font.BOLD, 13));

        searchField = new JTextField(20);
        searchField.setFont(new Font("Arial", Font.PLAIN, 13));

        JButton searchButton = new JButton("Search");
        styleButton(searchButton);

        JButton refreshButton = new JButton("Refresh");
        styleButton(refreshButton);

        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(refreshButton);

        // Table Model
        model = new DefaultTableModel(
                new String[]{
                    "Donation ID",
                    "Donor ID",
                    "Donor Name",
                    "Blood Group",
                    "Donation Date",
                    "Units",
                    "Hospital Name",
                    "Status"
                }, 0
        ) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        // Donation Table
        donationTable = new JTable(model);
        donationTable.setRowHeight(28);
        donationTable.setFont(new Font("Arial", Font.PLAIN, 12));

        donationTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 12)
        );

        donationTable.getTableHeader().setBackground(maroon);
        donationTable.getTableHeader().setForeground(white);

        donationTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        int[] widths = {85, 75, 120, 90, 110, 55, 160, 100};

        for (int i = 0; i < widths.length; i++) {
            donationTable.getColumnModel()
                    .getColumn(i).setPreferredWidth(widths[i]);
        }

        sorter = new TableRowSorter<DefaultTableModel>(model);
        donationTable.setRowSorter(sorter);

        JScrollPane scrollPane = new JScrollPane(
                donationTable,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED
        );

        JPanel centerPanel = new JPanel(new BorderLayout(5, 5));
        centerPanel.setBackground(cream);
        centerPanel.add(searchPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // Bottom Buttons
        buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 15, 8)
        );
        buttonPanel.setBackground(cream);

        JLabel statusLabel = new JLabel("Update Status:");
        statusLabel.setFont(new Font("Arial", Font.BOLD, 13));

        statusBox = new JComboBox<String>(
                new String[]{
                    "Pending",
                    "Approved",
                    "Rejected",
                    "Completed"
                }
        );

        JButton updateButton = new JButton("Update Status");
        styleButton(updateButton);

        JButton backButton = new JButton("Back");
        styleButton(backButton);

        buttonPanel.add(statusLabel);
        buttonPanel.add(statusBox);
        buttonPanel.add(updateButton);
        buttonPanel.add(backButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel, BorderLayout.CENTER);

        // Search Button
        searchButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                searchRecords();
            }
        });

        // Enter Key Search
        searchField.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                searchRecords();
            }
        });

        // Refresh Button
        refreshButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                searchField.setText("");
                sorter.setRowFilter(null);
                loadDonationRecords();
            }
        });

        // Update Status Button
        updateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                updateStatus();
            }
        });

        // Back Button - Go to Overview
        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                goToOverview();
            }
        });

        loadDonationRecords();
    }

    // Go to Admin Dashboard Overview
    private void goToOverview() {
        dispose();
        new AdminDashboard().setVisible(true);
    }

    // Sidebar Button
    private void addMenuButton(
            String text,
            int y,
            ActionListener listener
    ) {

        JButton button = new JButton(text);

        button.setBounds(15, y, 140, 38);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setBackground(maroon);
        button.setForeground(white);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addActionListener(listener);

        sidebar.add(button);
    }

    // Button Style
    private void styleButton(JButton button) {

        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setBackground(maroon);
        button.setForeground(white);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    // Load Donation Records
    private void loadDonationRecords() {

        model.setRowCount(0);

        String sql = "SELECT dh.Donation_ID, dh.Donor_ID, "
                + "d.Name, d.Blood_Group, dh.Donation_Date, "
                + "dh.Units, dh.Hospital_Name, dh.Status "
                + "FROM DonationHistory dh "
                + "JOIN Donor d ON dh.Donor_ID = d.Donor_ID "
                + "ORDER BY dh.Donation_ID DESC";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement pst = con.prepareStatement(sql);
                ResultSet rs = pst.executeQuery()
        ) {

            while (rs.next()) {

                model.addRow(new Object[]{
                    rs.getInt("Donation_ID"),
                    rs.getInt("Donor_ID"),
                    rs.getString("Name"),
                    rs.getString("Blood_Group"),
                    rs.getDate("Donation_Date"),
                    rs.getInt("Units"),
                    rs.getString("Hospital_Name"),
                    rs.getString("Status")
                });
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error loading donation records: "
                    + e.getMessage()
            );
        }
    }

    // Search Records
    private void searchRecords() {

        String search = searchField.getText().trim();

        if (search.isEmpty()) {

            sorter.setRowFilter(null);

        } else {

            sorter.setRowFilter(
                    RowFilter.regexFilter(
                            "(?i)"
                            + java.util.regex.Pattern.quote(search)
                    )
            );
        }
    }

    // Update Donation Status
    private void updateStatus() {

        int selectedRow = donationTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a donation record first."
            );

            return;
        }

        int modelRow = donationTable.convertRowIndexToModel(
                selectedRow
        );

        int donationId = Integer.parseInt(
                model.getValueAt(modelRow, 0).toString()
        );

        String newStatus = statusBox.getSelectedItem().toString();

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Update donation status to " + newStatus + "?",
                "Confirm Status Update",
                JOptionPane.YES_NO_OPTION
        );

        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        String sql = "UPDATE DonationHistory SET Status=? "
                + "WHERE Donation_ID=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement pst = con.prepareStatement(sql)
        ) {

            pst.setString(1, newStatus);
            pst.setInt(2, donationId);

            int result = pst.executeUpdate();

            if (result > 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Donation status updated successfully!"
                );

                loadDonationRecords();
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error updating status: " + e.getMessage()
            );
        }
    }

    public static void main(String[] args) {
        new DonationRecords().setVisible(true);
    }
}
