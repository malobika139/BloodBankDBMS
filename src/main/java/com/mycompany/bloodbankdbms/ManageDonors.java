
package com.mycompany.bloodbankdbms;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

public class ManageDonors extends JFrame {

    JPanel headerPanel, topPanel, buttonPanel, northPanel;
    JTable donorTable;
    DefaultTableModel model;
    JTextField searchField;
    TableRowSorter<DefaultTableModel> sorter;

    Color cream = new Color(245, 239, 228);
    Color maroon = new Color(92, 20, 20);
    Color darkMaroon = new Color(65, 12, 12);
    Color gold = new Color(190, 150, 85);
    Color white = new Color(255, 252, 245);

    public ManageDonors() {

        setTitle("Manage Donors");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(cream);

        northPanel = new JPanel(new BorderLayout());
        northPanel.setBackground(cream);

        headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(maroon);
        headerPanel.setPreferredSize(new Dimension(900, 55));

        JLabel heading = new JLabel("  MANAGE DONORS");
        heading.setFont(new Font("Arial", Font.BOLD, 20));
        heading.setForeground(Color.WHITE);
        headerPanel.add(heading, BorderLayout.WEST);

        northPanel.add(headerPanel, BorderLayout.NORTH);

        topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 15));
        topPanel.setBackground(cream);

        JLabel searchLabel = new JLabel("Search by Blood Group:");
        searchLabel.setFont(new Font("Arial", Font.BOLD, 14));
        searchLabel.setForeground(maroon);

        searchField = new JTextField(18);
        searchField.setFont(new Font("Arial", Font.PLAIN, 14));
        searchField.setToolTipText("Enter Blood Group (e.g. O+, A+, B+)");

        JButton searchButton = createButton("Search");
        JButton refreshButton = createButton("Refresh");

        topPanel.add(searchLabel);
        topPanel.add(searchField);
        topPanel.add(searchButton);
        topPanel.add(refreshButton);

        northPanel.add(topPanel, BorderLayout.SOUTH);

        add(northPanel, BorderLayout.NORTH);

        String[] columns = {
            "Donor ID", "Name", "Username", "Blood Group",
            "Age", "Gender", "Phone", "Availability",
            "City", "District", "Country", "Next Eligible Date"
        };

        model = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        donorTable = new JTable(model);
        donorTable.setFont(new Font("Arial", Font.PLAIN, 13));
        donorTable.setRowHeight(30);
        donorTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        donorTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        donorTable.getTableHeader().setBackground(maroon);
        donorTable.getTableHeader().setForeground(Color.WHITE);
        donorTable.setSelectionBackground(new Color(220, 195, 160));
        donorTable.setSelectionForeground(Color.BLACK);

        donorTable.getColumnModel().getColumn(0).setPreferredWidth(80);
        donorTable.getColumnModel().getColumn(1).setPreferredWidth(150);
        donorTable.getColumnModel().getColumn(2).setPreferredWidth(130);
        donorTable.getColumnModel().getColumn(3).setPreferredWidth(100);
        donorTable.getColumnModel().getColumn(4).setPreferredWidth(70);
        donorTable.getColumnModel().getColumn(5).setPreferredWidth(100);
        donorTable.getColumnModel().getColumn(6).setPreferredWidth(150);
        donorTable.getColumnModel().getColumn(7).setPreferredWidth(120);
        donorTable.getColumnModel().getColumn(8).setPreferredWidth(120);
        donorTable.getColumnModel().getColumn(9).setPreferredWidth(120);
        donorTable.getColumnModel().getColumn(10).setPreferredWidth(120);
        donorTable.getColumnModel().getColumn(11).setPreferredWidth(140);

        sorter = new TableRowSorter<DefaultTableModel>(model);
        donorTable.setRowSorter(sorter);

        JScrollPane scrollPane = new JScrollPane(
                donorTable,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED
        );

        scrollPane.setBorder(
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
        );

        scrollPane.getViewport().setBackground(white);

        add(scrollPane, BorderLayout.CENTER);

        buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 20, 15)
        );

        buttonPanel.setBackground(cream);

        JButton editButton = createButton("Edit Donor");
        JButton deleteButton = createButton("Delete Donor");
        JButton backButton = createButton("Back");

        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(backButton);

        add(buttonPanel, BorderLayout.SOUTH);

        searchButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                searchDonor();
            }
        });

        searchField.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                searchDonor();
            }
        });

        refreshButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                searchField.setText("");
                sorter.setRowFilter(null);
                loadDonors();
            }
        });

        editButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                editDonor();
            }
        });

        deleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                deleteDonor();
            }
        });

        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        loadDonors();
        setVisible(true);
    }

    public JButton createButton(String name) {

        JButton button = new JButton(name);
        button.setBackground(darkMaroon);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    public void loadDonors() {

        model.setRowCount(0);

        try {

            Connection con = DBConnection.getConnection();

            if (con == null) {
                JOptionPane.showMessageDialog(
                        this, "Database connection failed!"
                );
                return;
            }

            String sql = "SELECT Donor_ID, Name, Username, Blood_Group, "
                    + "Age, Gender, Phone, Country_Code, Availability, "
                    + "City, District, Country, Next_Eligible_Date "
                    + "FROM Donor ORDER BY Donor_ID";

            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                String countryCode = rs.getString("Country_Code");
                String phone = rs.getString("Phone");

                String fullPhone;

                if (countryCode == null || countryCode.trim().isEmpty()) {
                    fullPhone = phone;
                } else {
                    fullPhone = countryCode + " " + phone;
                }

                Date nextDate = rs.getDate("Next_Eligible_Date");

                Object[] row = {
                    rs.getInt("Donor_ID"),
                    rs.getString("Name"),
                    rs.getString("Username"),
                    rs.getString("Blood_Group"),
                    rs.getInt("Age"),
                    rs.getString("Gender"),
                    fullPhone,
                    rs.getInt("Availability") == 1
                            ? "Available" : "Unavailable",
                    rs.getString("City"),
                    rs.getString("District"),
                    rs.getString("Country"),
                    nextDate == null ? "N/A" : nextDate.toString()
                };

                model.addRow(row);
            }

            rs.close();
            pst.close();
            con.close();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    public void searchDonor() {

        String search = searchField.getText().trim();

        if (search.isEmpty()) {
            sorter.setRowFilter(null);
        } else {

            sorter.setRowFilter(
                    RowFilter.regexFilter(
                            "(?i)" + java.util.regex.Pattern.quote(search),
                            3
                    )
            );
        }
    }

    public void editDonor() {

        int selectedRow = donorTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this, "Please select a donor first."
            );
            return;
        }

        int modelRow = donorTable.convertRowIndexToModel(selectedRow);

        int donorId = Integer.parseInt(
                model.getValueAt(modelRow, 0).toString()
        );

        String[] labels = {
            "Name", "Username", "Blood Group", "Age", "Gender",
            "Phone", "Address", "Height", "Weight", "Availability",
            "Country Code", "House/Road", "Area", "City",
            "District", "Postal Code", "Country"
        };

        String[] columns = {
            "Name", "Username", "Blood_Group", "Age", "Gender",
            "Phone", "Address", "Height", "Weight", "Availability",
            "Country_Code", "House_Road", "Area", "City",
            "District", "Postal_Code", "Country"
        };

        JTextField[] fields = new JTextField[labels.length];

        try {

            Connection con = DBConnection.getConnection();

            if (con == null) {
                JOptionPane.showMessageDialog(
                        this, "Database connection failed!"
                );
                return;
            }

            String sql = "SELECT * FROM Donor WHERE Donor_ID=?";

            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, donorId);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                JPanel panel = new JPanel(
                        new GridLayout(0, 2, 8, 8)
                );

                for (int i = 0; i < labels.length; i++) {

                    panel.add(new JLabel(labels[i] + ":"));

                    String value = rs.getString(columns[i]);

                    fields[i] = new JTextField(
                            value == null ? "" : value
                    );

                    panel.add(fields[i]);
                }

                rs.close();
                pst.close();
                con.close();

                int choice = JOptionPane.showConfirmDialog(
                        this,
                        new JScrollPane(panel),
                        "Edit Donor - ID: " + donorId,
                        JOptionPane.OK_CANCEL_OPTION,
                        JOptionPane.PLAIN_MESSAGE
                );

                if (choice == JOptionPane.OK_OPTION) {
                    updateDonor(donorId, fields);
                }

            } else {

                rs.close();
                pst.close();
                con.close();

                JOptionPane.showMessageDialog(
                        this, "Donor not found!"
                );
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    public void updateDonor(int donorId, JTextField[] fields) {

        try {

            int age = Integer.parseInt(fields[3].getText().trim());
            double height = Double.parseDouble(fields[7].getText().trim());
            double weight = Double.parseDouble(fields[8].getText().trim());
            int availability = Integer.parseInt(fields[9].getText().trim());

            if (age < 1 || height <= 0 || weight <= 0
                    || (availability != 0 && availability != 1)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter valid Age, Height, Weight and Availability."
                );
                return;
            }

            for (int i = 0; i < fields.length; i++) {

                if (fields[i].getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(
                            this,
                            labelsForEmptyField(i) + " cannot be empty."
                    );
                    return;
                }
            }

            Connection con = DBConnection.getConnection();

            if (con == null) {
                JOptionPane.showMessageDialog(
                        this, "Database connection failed!"
                );
                return;
            }

            String sql = "UPDATE Donor SET "
                    + "Name=?, Username=?, Blood_Group=?, Age=?, Gender=?, "
                    + "Phone=?, Address=?, Height=?, Weight=?, Availability=?, "
                    + "Country_Code=?, House_Road=?, Area=?, City=?, "
                    + "District=?, Postal_Code=?, Country=? "
                    + "WHERE Donor_ID=?";

            PreparedStatement pst = con.prepareStatement(sql);

            for (int i = 0; i < fields.length; i++) {
                pst.setString(i + 1, fields[i].getText().trim());
            }

            pst.setInt(18, donorId);

            int result = pst.executeUpdate();

            pst.close();
            con.close();

            if (result > 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Donor information updated successfully!"
                );

                loadDonors();
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Age, Height, Weight and Availability must be numeric."
            );

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    public String labelsForEmptyField(int index) {

        String[] labels = {
            "Name", "Username", "Blood Group", "Age", "Gender",
            "Phone", "Address", "Height", "Weight", "Availability",
            "Country Code", "House/Road", "Area", "City",
            "District", "Postal Code", "Country"
        };

        return labels[index];
    }

    public void deleteDonor() {

        int selectedRow = donorTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this, "Please select a donor first."
            );
            return;
        }

        int modelRow = donorTable.convertRowIndexToModel(selectedRow);

        int donorId = Integer.parseInt(
                model.getValueAt(modelRow, 0).toString()
        );

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this donor?",
                "Delete Donor",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            try {

                Connection con = DBConnection.getConnection();

                if (con == null) {
                    JOptionPane.showMessageDialog(
                            this, "Database connection failed!"
                    );
                    return;
                }

                String sql = "DELETE FROM Donor WHERE Donor_ID=?";

                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, donorId);

                pst.executeUpdate();

                pst.close();
                con.close();

                JOptionPane.showMessageDialog(
                        this, "Donor deleted successfully!"
                );

                loadDonors();

            } catch (SQLException e) {

                JOptionPane.showMessageDialog(
                        this,
                        "Could not delete donor. This donor may have related donation records.\n"
                        + e.getMessage()
                );
            }
        }
    }
}
