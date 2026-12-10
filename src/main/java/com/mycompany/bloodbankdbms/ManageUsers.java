package com.mycompany.bloodbankdbms;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

public class ManageUsers extends JFrame {

    JPanel sidebar, headerPanel, contentPanel, topPanel, buttonPanel;
    JTable userTable;
    DefaultTableModel model;
    JTextField searchField;
    TableRowSorter<DefaultTableModel> sorter;

    Color cream = new Color(245, 239, 228);
    Color maroon = new Color(92, 20, 20);
    Color darkMaroon = new Color(65, 12, 12);
    Color gold = new Color(190, 150, 85);
    Color white = new Color(255, 252, 245);

    public ManageUsers() {

        setTitle("Manage Users");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Header
        headerPanel = new JPanel(new BorderLayout());
        headerPanel.setPreferredSize(new Dimension(900, 40));
        headerPanel.setBackground(maroon);

        JLabel heading = new JLabel("BLOOD BANK MANAGEMENT SYSTEM");
        heading.setFont(new Font("Arial", Font.BOLD, 16));
        heading.setForeground(Color.WHITE);
        heading.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 0));

        JLabel adminLabel = new JLabel("ADMIN PANEL");
        adminLabel.setFont(new Font("Arial", Font.BOLD, 14));
        adminLabel.setForeground(new Color(245, 215, 160));
        adminLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 20));

        headerPanel.add(heading, BorderLayout.WEST);
        headerPanel.add(adminLabel, BorderLayout.EAST);

        add(headerPanel, BorderLayout.NORTH);

        // Sidebar
        sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(170, 520));
        sidebar.setBackground(darkMaroon);
        sidebar.setLayout(null);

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
                dispose();
                new ManageDonors().setVisible(true);
            }
        });

        addMenuButton("Manage Users", 145, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                searchField.setText("");
                sorter.setRowFilter(null);
                loadUsers();
            }
        });

        addMenuButton("Donation Records", 190, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                new DonationRecords().setVisible(true);
            }
        });

        addMenuButton("Blood Stock", 235, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                new BloodStock().setVisible(true);
            }
        });

        addMenuButton("Blood Requests", 280, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                new BloodRequests().setVisible(true);
            }
        });

        addMenuButton("Reports", 325, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                new Reports().setVisible(true);
            }
        });

        addMenuButton("Logout", 370, new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                int choice = JOptionPane.showConfirmDialog(
                        ManageUsers.this,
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

        // Main Content
        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(cream);

        // Search Panel
        topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 12));
        topPanel.setBackground(cream);

        JLabel searchLabel = new JLabel("Search by Username:");
        searchLabel.setFont(new Font("Arial", Font.BOLD, 14));
        searchLabel.setForeground(maroon);

        searchField = new JTextField(18);
        searchField.setFont(new Font("Arial", Font.PLAIN, 14));

        JButton searchButton = new JButton("Search");
        styleButton(searchButton);

        JButton refreshButton = new JButton("Refresh");
        styleButton(refreshButton);

        topPanel.add(searchLabel);
        topPanel.add(searchField);
        topPanel.add(searchButton);
        topPanel.add(refreshButton);

        contentPanel.add(topPanel, BorderLayout.NORTH);

        // User Table
        model = new DefaultTableModel(
                new String[]{"User ID", "Name", "Username", "Email", "Phone"},
                0
        ) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        userTable = new JTable(model);
        userTable.setFont(new Font("Arial", Font.PLAIN, 13));
        userTable.setRowHeight(30);
        userTable.setSelectionBackground(new Color(230, 210, 180));
        userTable.setSelectionForeground(Color.BLACK);
        userTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        userTable.getTableHeader().setBackground(maroon);
        userTable.getTableHeader().setForeground(Color.WHITE);
        userTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        userTable.getColumnModel().getColumn(0).setPreferredWidth(80);
        userTable.getColumnModel().getColumn(1).setPreferredWidth(130);
        userTable.getColumnModel().getColumn(2).setPreferredWidth(120);
        userTable.getColumnModel().getColumn(3).setPreferredWidth(180);
        userTable.getColumnModel().getColumn(4).setPreferredWidth(150);

        sorter = new TableRowSorter<DefaultTableModel>(model);
        userTable.setRowSorter(sorter);

        JScrollPane scrollPane = new JScrollPane(userTable);

        scrollPane.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        scrollPane.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED
        );

        contentPanel.add(scrollPane, BorderLayout.CENTER);

        // Bottom Buttons
        buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        buttonPanel.setBackground(cream);

        JButton editButton = new JButton("Edit User");
        styleButton(editButton);

        JButton deleteButton = new JButton("Delete User");
        styleButton(deleteButton);

        JButton backButton = new JButton("Back");
        backButton.setBackground(new Color(75, 75, 75));
        backButton.setForeground(Color.WHITE);
        backButton.setFont(new Font("Arial", Font.BOLD, 13));
        backButton.setFocusPainted(false);
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(backButton);

        contentPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(contentPanel, BorderLayout.CENTER);

        // Search Button
        searchButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                searchUsers();
            }
        });

        searchField.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                searchUsers();
            }
        });

        // Refresh Button
        refreshButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                searchField.setText("");
                sorter.setRowFilter(null);
                loadUsers();
            }
        });

        // Edit Button
        editButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                editUser();
            }
        });

        // Delete Button
        deleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                deleteUser();
            }
        });

        // Back Button
        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                new AdminDashboard().setVisible(true);
            }
        });

        loadUsers();
    }

    // Sidebar Button
    public void addMenuButton(String name, int y, ActionListener action) {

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

    // Button Style
    public void styleButton(JButton button) {

        button.setBackground(darkMaroon);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    // Load Users
    public void loadUsers() {

        model.setRowCount(0);

        String sql = "SELECT User_ID, Name, Username, Email, "
                + "Phone, Country_Code FROM `user` ORDER BY User_ID";

        try {

            Connection con = DBConnection.getConnection();
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                String phone = "";

                String countryCode = rs.getString("Country_Code");
                String phoneNumber = rs.getString("Phone");

                if (countryCode != null) {
                    phone = countryCode;
                }

                if (phoneNumber != null) {
                    phone = phone + phoneNumber;
                }

                model.addRow(new Object[]{
                    rs.getInt("User_ID"),
                    rs.getString("Name"),
                    rs.getString("Username"),
                    rs.getString("Email"),
                    phone
                });
            }

            rs.close();
            pst.close();
            con.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Error loading users: " + e.getMessage()
            );
        }
    }

    // Search Users
    public void searchUsers() {

        String search = searchField.getText().trim();

        if (search.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(
                    RowFilter.regexFilter(
                            "(?i)" + java.util.regex.Pattern.quote(search),
                            2
                    )
            );
        }
    }

    // Edit User
    public void editUser() {

        int selectedRow = userTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a user first."
            );
            return;
        }

        int modelRow = userTable.convertRowIndexToModel(selectedRow);
        int userId = (int) model.getValueAt(modelRow, 0);

        String sql = "SELECT * FROM `user` WHERE User_ID=?";

        try {

            Connection con = DBConnection.getConnection();
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, userId);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                JTextField nameField = new JTextField(rs.getString("Name"));
                JTextField usernameField = new JTextField(
                        rs.getString("Username")
                );

                JTextField emailField = new JTextField(
                        rs.getString("Email") == null
                        ? "" : rs.getString("Email")
                );

                JTextField countryCodeField = new JTextField(
                        rs.getString("Country_Code") == null
                        ? "" : rs.getString("Country_Code")
                );

                JTextField phoneField = new JTextField(
                        rs.getString("Phone") == null
                        ? "" : rs.getString("Phone")
                );

                JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));

                panel.add(new JLabel("Name:"));
                panel.add(nameField);

                panel.add(new JLabel("Username:"));
                panel.add(usernameField);

                panel.add(new JLabel("Email:"));
                panel.add(emailField);

                panel.add(new JLabel("Country Code:"));
                panel.add(countryCodeField);

                panel.add(new JLabel("Phone:"));
                panel.add(phoneField);

                int result = JOptionPane.showConfirmDialog(
                        this,
                        panel,
                        "Edit User",
                        JOptionPane.OK_CANCEL_OPTION,
                        JOptionPane.PLAIN_MESSAGE
                );

                if (result == JOptionPane.OK_OPTION) {

                    String name = nameField.getText().trim();
                    String username = usernameField.getText().trim();
                    String email = emailField.getText().trim();
                    String countryCode = countryCodeField.getText().trim();
                    String phone = phoneField.getText().trim();

                    if (name.isEmpty() || username.isEmpty()) {

                        JOptionPane.showMessageDialog(
                                this,
                                "Name and Username are required."
                        );

                    } else {

                        String updateSql = "UPDATE `user` SET Name=?, "
                                + "Username=?, Email=?, Country_Code=?, Phone=? "
                                + "WHERE User_ID=?";

                        PreparedStatement updatePst
                                = con.prepareStatement(updateSql);

                        updatePst.setString(1, name);
                        updatePst.setString(2, username);

                        if (email.isEmpty()) {
                            updatePst.setNull(3, Types.VARCHAR);
                        } else {
                            updatePst.setString(3, email);
                        }

                        if (countryCode.isEmpty()) {
                            updatePst.setNull(4, Types.VARCHAR);
                        } else {
                            updatePst.setString(4, countryCode);
                        }

                        if (phone.isEmpty()) {
                            updatePst.setNull(5, Types.VARCHAR);
                        } else {
                            updatePst.setString(5, phone);
                        }

                        updatePst.setInt(6, userId);

                        updatePst.executeUpdate();

                        JOptionPane.showMessageDialog(
                                this,
                                "User updated successfully!"
                        );

                        updatePst.close();
                        loadUsers();
                    }
                }
            }

            rs.close();
            pst.close();
            con.close();

        } catch (SQLIntegrityConstraintViolationException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Username or Email already exists."
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error updating user: " + e.getMessage()
            );
        }
    }

    // Delete User
    public void deleteUser() {

        int selectedRow = userTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a user first."
            );
            return;
        }

        int modelRow = userTable.convertRowIndexToModel(selectedRow);
        int userId = (int) model.getValueAt(modelRow, 0);

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this user?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            String sql = "DELETE FROM `user` WHERE User_ID=?";

            try {

                Connection con = DBConnection.getConnection();
                PreparedStatement pst = con.prepareStatement(sql);

                pst.setInt(1, userId);
                pst.executeUpdate();

                JOptionPane.showMessageDialog(
                        this,
                        "User deleted successfully!"
                );

                pst.close();
                con.close();

                loadUsers();

            } catch (Exception e) {

                JOptionPane.showMessageDialog(
                        this,
                        "Unable to delete user: " + e.getMessage()
                );
            }
        }
    }
}