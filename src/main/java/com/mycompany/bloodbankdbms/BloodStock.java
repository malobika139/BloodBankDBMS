
package com.mycompany.bloodbankdbms;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

public class BloodStock extends JFrame {

    JPanel headerPanel, sidebar, mainPanel, searchPanel, buttonPanel;
    JTable stockTable;
    DefaultTableModel model;
    JTextField searchField, unitsField;
    JComboBox<String> bloodGroupBox;
    TableRowSorter<DefaultTableModel> sorter;

    javax.swing.Timer stockTimer;

    Color cream = new Color(245, 239, 228);
    Color maroon = new Color(92, 20, 20);
    Color darkMaroon = new Color(65, 12, 12);
    Color gold = new Color(190, 150, 85);
    Color white = new Color(255, 252, 245);

    public BloodStock() {

        setTitle("Blood Stock");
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

        addMenuButton("Overview", 55, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                goToOverview();
            }
        });

        addMenuButton("Manage Donors", 100, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                stopStockTimer();
                dispose();
                new ManageDonors().setVisible(true);
            }
        });

        addMenuButton("Manage Users", 145, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                stopStockTimer();
                dispose();
                new ManageUsers().setVisible(true);
            }
        });

        addMenuButton("Donation Records", 190, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                stopStockTimer();
                dispose();
                new DonationRecords().setVisible(true);
            }
        });

        addMenuButton("Blood Stock", 235, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                refreshStock();
            }
        });

        addMenuButton("Blood Requests", 280, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                stopStockTimer();
                dispose();
                new BloodRequests().setVisible(true);
            }
        });

        addMenuButton("Reports", 325, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                stopStockTimer();
                dispose();
                new Reports().setVisible(true);
            }
        });

        addMenuButton("Logout", 370, new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                int choice = JOptionPane.showConfirmDialog(
                        BloodStock.this,
                        "Are you sure you want to logout?",
                        "Logout",
                        JOptionPane.YES_NO_OPTION
                );

                if (choice == JOptionPane.YES_OPTION) {

                    stopStockTimer();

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

        JLabel title = new JLabel("BLOOD STOCK MANAGEMENT");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(maroon);
        title.setHorizontalAlignment(JLabel.CENTER);

        mainPanel.add(title, BorderLayout.NORTH);

        // Search Panel
        searchPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 8)
        );
        searchPanel.setBackground(cream);

        JLabel searchLabel = new JLabel("Search Blood Group:");
        searchLabel.setFont(new Font("Arial", Font.BOLD, 13));

        searchField = new JTextField(12);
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
                    "Blood Group",
                    "Units Available",
                    "Stock Status"
                }, 0
        ) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        // Blood Stock Table
        stockTable = new JTable(model);
        stockTable.setRowHeight(32);
        stockTable.setFont(new Font("Arial", Font.PLAIN, 13));

        stockTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        stockTable.getTableHeader().setBackground(maroon);
        stockTable.getTableHeader().setForeground(white);

        sorter = new TableRowSorter<DefaultTableModel>(model);
        stockTable.setRowSorter(sorter);

        JScrollPane scrollPane = new JScrollPane(stockTable);

        JPanel centerPanel = new JPanel(new BorderLayout(5, 5));
        centerPanel.setBackground(cream);
        centerPanel.add(searchPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // Bottom Button Panel
        buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 10, 8)
        );
        buttonPanel.setBackground(cream);

        JLabel groupLabel = new JLabel("Blood Group:");
        JLabel unitsLabel = new JLabel("Units:");

        bloodGroupBox = new JComboBox<String>(
                new String[]{
                    "A+", "A-", "B+", "B-",
                    "AB+", "AB-", "O+", "O-"
                }
        );

        unitsField = new JTextField(5);

        JButton addButton = new JButton("Add Units");
        styleButton(addButton);

        JButton updateButton = new JButton("Update Stock");
        styleButton(updateButton);

        JButton backButton = new JButton("Back");
        styleButton(backButton);

        buttonPanel.add(groupLabel);
        buttonPanel.add(bloodGroupBox);
        buttonPanel.add(unitsLabel);
        buttonPanel.add(unitsField);
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(backButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel, BorderLayout.CENTER);

        // Search Button
        searchButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                searchBloodGroup();
            }
        });

        // Search using Enter
        searchField.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                searchBloodGroup();
            }
        });

        // Refresh Button
        refreshButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                refreshStock();
            }
        });

        // Add Units Button
        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addUnits();
            }
        });

        // Update Stock Button
        updateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                updateStock();
            }
        });

        // Back Button
        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                goToOverview();
            }
        });

        // Load stock when page opens
        loadBloodStock();

        // Auto refresh every 3 seconds
        stockTimer = new javax.swing.Timer(3000, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                loadBloodStock();
            }
        });

        stockTimer.start();

        // Stop timer when window closes
        addWindowListener(new WindowAdapter() {
            public void windowClosed(WindowEvent e) {
                stopStockTimer();
            }
        });
    }

    // Stop Auto Refresh
    private void stopStockTimer() {
        if (stockTimer != null) {
            stockTimer.stop();
        }
    }

    // Refresh Stock Table
    private void refreshStock() {
        searchField.setText("");
        sorter.setRowFilter(null);
        loadBloodStock();
    }

    // Go to Admin Dashboard
    private void goToOverview() {
        stopStockTimer();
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

    // Load Stock from Database
    private void loadBloodStock() {

        String sql = "SELECT Blood_Group, Units_Available "
                + "FROM BloodStock ORDER BY Blood_Group";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement pst = con.prepareStatement(sql);
                ResultSet rs = pst.executeQuery()
        ) {

            model.setRowCount(0);

            while (rs.next()) {

                int units = rs.getInt("Units_Available");
                String status;

                if (units == 0) {
                    status = "Out of Stock";
                } else if (units <= 5) {
                    status = "Low Stock";
                } else {
                    status = "Available";
                }

                model.addRow(new Object[]{
                    rs.getString("Blood_Group"),
                    units,
                    status
                });
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error loading blood stock: " + e.getMessage()
            );
        }
    }

    // Search Blood Group
    private void searchBloodGroup() {

        String search = searchField.getText().trim();

        if (search.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(
                    RowFilter.regexFilter(
                            "(?i)" + java.util.regex.Pattern.quote(search),
                            0
                    )
            );
        }
    }

    // Add Units to Existing Stock
    private void addUnits() {

        String bloodGroup = bloodGroupBox.getSelectedItem().toString();
        String unitsText = unitsField.getText().trim();

        if (unitsText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter units first!");
            return;
        }

        try {

            int units = Integer.parseInt(unitsText);

            if (units <= 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Units must be greater than 0!"
                );
                return;
            }

            String sql = "UPDATE BloodStock SET "
                    + "Units_Available = Units_Available + ? "
                    + "WHERE Blood_Group = ?";

            try (
                    Connection con = DBConnection.getConnection();
                    PreparedStatement pst = con.prepareStatement(sql)
            ) {

                pst.setInt(1, units);
                pst.setString(2, bloodGroup);

                int result = pst.executeUpdate();

                if (result > 0) {

                    JOptionPane.showMessageDialog(
                            this,
                            units + " units added successfully!"
                    );

                    unitsField.setText("");
                    loadBloodStock();

                } else {
                    JOptionPane.showMessageDialog(
                            this,
                            "Blood group not found in BloodStock!"
                    );
                }
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid number!"
            );

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error adding units: " + e.getMessage()
            );
        }
    }

    // Update Stock to Specific Units
    private void updateStock() {

        String bloodGroup = bloodGroupBox.getSelectedItem().toString();
        String unitsText = unitsField.getText().trim();

        if (unitsText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter units first!");
            return;
        }

        try {

            int units = Integer.parseInt(unitsText);

            if (units < 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Units cannot be negative!"
                );
                return;
            }

            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Set " + bloodGroup + " stock to "
                    + units + " units?",
                    "Confirm Stock Update",
                    JOptionPane.YES_NO_OPTION
            );

            if (choice != JOptionPane.YES_OPTION) {
                return;
            }

            String sql = "UPDATE BloodStock SET Units_Available=? "
                    + "WHERE Blood_Group=?";

            try (
                    Connection con = DBConnection.getConnection();
                    PreparedStatement pst = con.prepareStatement(sql)
            ) {

                pst.setInt(1, units);
                pst.setString(2, bloodGroup);

                int result = pst.executeUpdate();

                if (result > 0) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Blood stock updated successfully!"
                    );

                    unitsField.setText("");
                    loadBloodStock();

                } else {
                    JOptionPane.showMessageDialog(
                            this,
                            "Blood group not found in BloodStock!"
                    );
                }
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid number!"
            );

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error updating stock: " + e.getMessage()
            );
        }
    }

    public static void main(String[] args) {
        new BloodStock().setVisible(true);
    }
}
