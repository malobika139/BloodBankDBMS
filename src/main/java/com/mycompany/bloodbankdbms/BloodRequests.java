
package com.mycompany.bloodbankdbms;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.event.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.util.regex.Pattern;

public class BloodRequests extends JFrame {

    JPanel headerPanel, sidebar, mainPanel, topPanel, buttonPanel;
    JTable requestTable;
    DefaultTableModel model;
    JTextField searchField;
    JComboBox<String> statusBox, sourceBox;
    TableRowSorter<DefaultTableModel> sorter;

    Color cream = new Color(245, 239, 228);
    Color maroon = new Color(92, 20, 20);
    Color darkMaroon = new Color(65, 12, 12);
    Color gold = new Color(190, 150, 85);
    Color white = new Color(255, 252, 245);

    public BloodRequests() {

        setTitle("BLOOD REQUESTS");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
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
                dispose();
                new ManageUsers().setVisible(true);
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
                searchField.setText("");
                loadRequests();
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
                        BloodRequests.this,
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

        JLabel title = new JLabel("Blood Requests");
        title.setBounds(25, 15, 400, 35);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(maroon);
        mainPanel.add(title);

        JLabel subtitle = new JLabel(
                "View and manage blood requests from users."
        );
        subtitle.setBounds(27, 50, 500, 25);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(new Color(100, 85, 70));
        mainPanel.add(subtitle);

        topPanel = new JPanel();
        topPanel.setBounds(25, 85, 680, 40);
        topPanel.setBackground(cream);
        topPanel.setLayout(null);
        mainPanel.add(topPanel);

        searchField = new JTextField();
        searchField.setBounds(0, 5, 300, 30);
        searchField.setFont(new Font("Arial", Font.PLAIN, 13));
        topPanel.add(searchField);

        JButton searchButton = new JButton("Search");
        searchButton.setBounds(310, 5, 90, 30);
        styleButton(searchButton);
        topPanel.add(searchButton);

        JButton refreshButton = new JButton("Refresh");
        refreshButton.setBounds(410, 5, 90, 30);
        styleButton(refreshButton);
        topPanel.add(refreshButton);

        searchButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                searchRequests();
            }
        });

        searchField.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                searchRequests();
            }
        });

        refreshButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                searchField.setText("");
                loadRequests();
            }
        });

        String[] columns = {
            "Request ID",
            "User ID",
            "Patient Name",
            "Blood Group",
            "Units",
            "Required Date",
            "Hospital",
            "Contact",
            "Status",
            "Blood Source"
        };

        model = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        requestTable = new JTable(model);
        requestTable.setFont(new Font("Arial", Font.PLAIN, 12));
        requestTable.setRowHeight(25);
        requestTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        requestTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        requestTable.setRowSelectionAllowed(true);
        requestTable.setColumnSelectionAllowed(false);

        requestTable.setSelectionBackground(
                new Color(220, 190, 170)
        );

        requestTable.setSelectionForeground(Color.BLACK);
        requestTable.setFillsViewportHeight(true);

        requestTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 12)
        );

        requestTable.getTableHeader().setBackground(maroon);
        requestTable.getTableHeader().setForeground(Color.WHITE);

        requestTable.getColumnModel().getColumn(0).setPreferredWidth(75);
        requestTable.getColumnModel().getColumn(1).setPreferredWidth(65);
        requestTable.getColumnModel().getColumn(2).setPreferredWidth(120);
        requestTable.getColumnModel().getColumn(3).setPreferredWidth(85);
        requestTable.getColumnModel().getColumn(4).setPreferredWidth(55);
        requestTable.getColumnModel().getColumn(5).setPreferredWidth(100);
        requestTable.getColumnModel().getColumn(6).setPreferredWidth(130);
        requestTable.getColumnModel().getColumn(7).setPreferredWidth(100);
        requestTable.getColumnModel().getColumn(8).setPreferredWidth(90);
        requestTable.getColumnModel().getColumn(9).setPreferredWidth(100);

        sorter = new TableRowSorter<DefaultTableModel>(model);
        requestTable.setRowSorter(sorter);

        JScrollPane scrollPane = new JScrollPane(requestTable);
        scrollPane.setBounds(25, 135, 680, 245);
        scrollPane.setBackground(white);
        mainPanel.add(scrollPane);

        buttonPanel = new JPanel();
        buttonPanel.setBounds(25, 395, 680, 100);
        buttonPanel.setBackground(cream);
        buttonPanel.setLayout(null);
        mainPanel.add(buttonPanel);

        JLabel statusLabel = new JLabel("Request Status:");
        statusLabel.setBounds(0, 5, 120, 30);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 13));
        statusLabel.setForeground(maroon);
        buttonPanel.add(statusLabel);

        statusBox = new JComboBox<String>(
                new String[]{
                    "Pending",
                    "Approved",
                    "Rejected",
                    "Completed"
                }
        );

        statusBox.setBounds(120, 5, 130, 30);
        buttonPanel.add(statusBox);

        JButton updateButton = new JButton("Update Status");
        updateButton.setBounds(260, 5, 130, 30);
        styleButton(updateButton);
        buttonPanel.add(updateButton);

        JButton assignButton = new JButton("Assign Donor");
        assignButton.setBounds(400, 5, 140, 30);
        styleButton(assignButton);
        buttonPanel.add(assignButton);

        JLabel sourceLabel = new JLabel("Blood Source:");
        sourceLabel.setBounds(0, 42, 100, 30);
        sourceLabel.setFont(new Font("Arial", Font.BOLD, 13));
        sourceLabel.setForeground(maroon);
        buttonPanel.add(sourceLabel);

        sourceBox = new JComboBox<String>(
                new String[]{
                    "Donor",
                    "Stock"
                }
        );

        sourceBox.setBounds(100, 42, 120, 30);
        buttonPanel.add(sourceBox);

        JButton saveSourceButton = new JButton("Save Source");
        saveSourceButton.setBounds(230, 42, 120, 30);
        styleButton(saveSourceButton);
        buttonPanel.add(saveSourceButton);

        updateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                updateStatus();
            }
        });

        assignButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                assignDonor();
            }
        });

        saveSourceButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                saveSource();
            }
        });

        requestTable.getSelectionModel().addListSelectionListener(
                new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent e) {

                if (!e.getValueIsAdjusting()) {

                    int selectedRow = requestTable.getSelectedRow();

                    if (selectedRow != -1) {

                        int modelRow = requestTable.convertRowIndexToModel(
                                selectedRow
                        );

                        statusBox.setSelectedItem(
                                model.getValueAt(modelRow, 8).toString()
                        );

                        sourceBox.setSelectedItem(
                                model.getValueAt(modelRow, 9).toString()
                        );
                    }
                }
            }
        });

        JLabel note = new JLabel(
                "Select a request, choose its source, then save."
        );
        note.setBounds(360, 42, 320, 30);
        note.setFont(new Font("Arial", Font.PLAIN, 11));
        note.setForeground(new Color(100, 85, 70));
        buttonPanel.add(note);

        loadRequests();
    }

    class DonorChoice {

        int donorId;
        String name;
        String phone;

        public DonorChoice(int donorId, String name, String phone) {
            this.donorId = donorId;
            this.name = name;
            this.phone = phone;
        }

        public String toString() {
            return "ID: " + donorId + " | "
                    + name + " | Phone: " + phone;
        }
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

    public void styleButton(JButton button) {

        button.setBackground(maroon);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public void loadRequests() {

        model.setRowCount(0);

        try {

            Connection con = DBConnection.getConnection();

            if (con == null) {
                JOptionPane.showMessageDialog(
                        this,
                        "Database connection failed!"
                );
                return;
            }

            String sql =
                    "SELECT Request_ID, User_ID, Patient_Name, "
                    + "Blood_Group, Units, Required_Date, "
                    + "Hospital_Name, Contact_Number, Status, "
                    + "Blood_Source "
                    + "FROM BloodRequest "
                    + "ORDER BY Request_ID DESC";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                String source = rs.getString("Blood_Source");

                if (source == null || source.trim().isEmpty()) {
                    source = "Stock";
                }

                model.addRow(new Object[]{
                    rs.getInt("Request_ID"),
                    rs.getInt("User_ID"),
                    rs.getString("Patient_Name"),
                    rs.getString("Blood_Group"),
                    rs.getInt("Units"),
                    rs.getDate("Required_Date"),
                    rs.getString("Hospital_Name"),
                    rs.getString("Contact_Number"),
                    rs.getString("Status"),
                    source
                });
            }

            rs.close();
            st.close();
            con.close();

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error loading blood requests:\n" + e.getMessage()
            );
        }
    }

    public void searchRequests() {

        String search = searchField.getText().trim();

        if (search.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(
                    RowFilter.regexFilter(
                            "(?i)" + Pattern.quote(search)
                    )
            );
        }
    }

    public void saveSource() {

        int selectedRow = requestTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a blood request first!"
            );
            return;
        }

        int modelRow = requestTable.convertRowIndexToModel(selectedRow);

        int requestId = Integer.parseInt(
                model.getValueAt(modelRow, 0).toString()
        );

        String currentStatus = model.getValueAt(
                modelRow, 8
        ).toString();

        if (currentStatus.equalsIgnoreCase("Completed")
                || currentStatus.equalsIgnoreCase("Rejected")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Completed or Rejected request source cannot be changed."
            );
            return;
        }

        String source = sourceBox.getSelectedItem().toString();

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Set Blood Source to " + source
                + " for Request ID " + requestId + "?",
                "Confirm Blood Source",
                JOptionPane.YES_NO_OPTION
        );

        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            Connection con = DBConnection.getConnection();

            if (con == null) {
                JOptionPane.showMessageDialog(
                        this,
                        "Database connection failed!"
                );
                return;
            }

            String sql =
                    "UPDATE BloodRequest "
                    + "SET Blood_Source=? "
                    + "WHERE Request_ID=?";

            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, source);
            pst.setInt(2, requestId);

            int updated = pst.executeUpdate();

            pst.close();
            con.close();

            if (updated == 1) {
                JOptionPane.showMessageDialog(
                        this,
                        "Blood Source saved successfully!"
                );
                loadRequests();
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error saving Blood Source:\n" + e.getMessage()
            );
        }
    }

    public void assignDonor() {

        int selectedRow = requestTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a blood request first!"
            );
            return;
        }

        int modelRow = requestTable.convertRowIndexToModel(selectedRow);

        int requestId = Integer.parseInt(
                model.getValueAt(modelRow, 0).toString()
        );

        String bloodGroup = model.getValueAt(
                modelRow, 3
        ).toString().trim();

        int requestedUnits = Integer.parseInt(
                model.getValueAt(modelRow, 4).toString()
        );

        String requestStatus = model.getValueAt(
                modelRow, 8
        ).toString();

        String source = model.getValueAt(
                modelRow, 9
        ).toString();

        if (!source.equalsIgnoreCase("Donor")) {
            JOptionPane.showMessageDialog(
                    this,
                    "This request source is Stock.\n"
                    + "Select Donor and click Save Source first."
            );
            return;
        }

        if (requestStatus.equalsIgnoreCase("Rejected")
                || requestStatus.equalsIgnoreCase("Completed")) {

            JOptionPane.showMessageDialog(
                    this,
                    "This request is already "
                    + requestStatus + ". Donor cannot be assigned."
            );
            return;
        }

        Connection con = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {

            con = DBConnection.getConnection();

            if (con == null) {
                JOptionPane.showMessageDialog(
                        this,
                        "Database connection failed!"
                );
                return;
            }

            String remainingSql =
                    "SELECT COALESCE(SUM(Units_Assigned), 0) "
                    + "AS AssignedUnits "
                    + "FROM RequestDonor "
                    + "WHERE Request_ID=? "
                    + "AND Assignment_Status <> 'Rejected'";

            pst = con.prepareStatement(remainingSql);
            pst.setInt(1, requestId);

            rs = pst.executeQuery();

            int assignedUnits = 0;

            if (rs.next()) {
                assignedUnits = rs.getInt("AssignedUnits");
            }

            rs.close();
            pst.close();
            rs = null;
            pst = null;

            int remainingUnits = requestedUnits - assignedUnits;

            if (remainingUnits <= 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "All requested units have already been assigned."
                );
                return;
            }

            String donorSql =
                    "SELECT d.Donor_ID, d.Name, d.Phone "
                    + "FROM Donor d "
                    + "WHERE UPPER(TRIM(d.Blood_Group))="
                    + "UPPER(TRIM(?)) "
                    + "AND (d.Availability=1 "
                    + "OR (d.Next_Eligible_Date IS NOT NULL "
                    + "AND d.Next_Eligible_Date <= CURRENT_DATE)) "
                    + "AND NOT EXISTS ("
                    + "SELECT 1 FROM RequestDonor rd "
                    + "WHERE rd.Request_ID=? "
                    + "AND rd.Donor_ID=d.Donor_ID "
                    + "AND rd.Assignment_Status <> 'Rejected'"
                    + ") "
                    + "ORDER BY d.Donor_ID";

            pst = con.prepareStatement(donorSql);
            pst.setString(1, bloodGroup);
            pst.setInt(2, requestId);

            rs = pst.executeQuery();

            java.util.ArrayList<DonorChoice> donorList =
                    new java.util.ArrayList<DonorChoice>();

            while (rs.next()) {

                donorList.add(
                        new DonorChoice(
                                rs.getInt("Donor_ID"),
                                rs.getString("Name"),
                                rs.getString("Phone")
                        )
                );
            }

            rs.close();
            pst.close();
            rs = null;
            pst = null;

            if (donorList.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "No available matching donor found for blood group "
                        + bloodGroup + "."
                );
                return;
            }

            Object[] donorOptions = donorList.toArray();

            Object selectedObject = JOptionPane.showInputDialog(
                    this,
                    "Select a matching donor for Request ID " + requestId,
                    "Assign Donor",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    donorOptions,
                    donorOptions[0]
            );

            if (selectedObject == null) {
                return;
            }

            DonorChoice selectedDonor =
                    (DonorChoice) selectedObject;

            int unitsToAssign = 1;

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Assign donor:\n"
                    + selectedDonor.name
                    + "\nDonor ID: " + selectedDonor.donorId
                    + "\nBlood Group: " + bloodGroup
                    + "\nUnits: " + unitsToAssign
                    + "\nRequest ID: " + requestId
                    + "\n\nConfirm assignment?",
                    "Confirm Donor Assignment",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }

            con.setAutoCommit(false);

            String insertSql =
                    "INSERT INTO RequestDonor "
                    + "(Request_ID, Donor_ID, Units_Assigned, "
                    + "Assignment_Status) "
                    + "VALUES (?, ?, ?, 'Assigned')";

            pst = con.prepareStatement(insertSql);
            pst.setInt(1, requestId);
            pst.setInt(2, selectedDonor.donorId);
            pst.setInt(3, unitsToAssign);

            pst.executeUpdate();
            pst.close();
            pst = null;

            if (requestStatus.equalsIgnoreCase("Pending")) {

                String updateSql =
                        "UPDATE BloodRequest "
                        + "SET Status='Approved' "
                        + "WHERE Request_ID=?";

                pst = con.prepareStatement(updateSql);
                pst.setInt(1, requestId);
                pst.executeUpdate();
                pst.close();
                pst = null;
            }

            con.commit();

            JOptionPane.showMessageDialog(
                    this,
                    "Matching donor assigned successfully!\n"
                    + "Donor: " + selectedDonor.name
                    + "\nBlood Group: " + bloodGroup
                    + "\nUnits Assigned: " + unitsToAssign
            );

            loadRequests();

        } catch (Exception e) {

            try {
                if (con != null) {
                    con.rollback();
                }
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }

            JOptionPane.showMessageDialog(
                    this,
                    "Error assigning donor:\n" + e.getMessage()
            );

        } finally {

            try {

                if (rs != null) {
                    rs.close();
                }

                if (pst != null) {
                    pst.close();
                }

                if (con != null) {
                    con.setAutoCommit(true);
                    con.close();
                }

            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public void updateStatus() {

        int selectedRow = requestTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a blood request first!"
            );
            return;
        }

        int modelRow = requestTable.convertRowIndexToModel(selectedRow);

        int requestId = Integer.parseInt(
                model.getValueAt(modelRow, 0).toString()
        );

        String newStatus = statusBox.getSelectedItem().toString();

        String currentStatus = model.getValueAt(
                modelRow, 8
        ).toString();

        if (newStatus.equalsIgnoreCase(currentStatus)) {
            JOptionPane.showMessageDialog(
                    this,
                    "This request already has this status."
            );
            return;
        }

        if (currentStatus.equalsIgnoreCase("Completed")) {
            JOptionPane.showMessageDialog(
                    this,
                    "Completed request status cannot be changed."
            );
            return;
        }

        if (currentStatus.equalsIgnoreCase("Rejected")
                && newStatus.equalsIgnoreCase("Completed")) {
            JOptionPane.showMessageDialog(
                    this,
                    "Rejected request cannot be completed."
            );
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                newStatus.equalsIgnoreCase("Completed")
                ? "Mark Request ID " + requestId
                + " as Completed?\nBlood Stock or Donation History will be updated."
                : "Update Request ID " + requestId
                + " status to " + newStatus + "?",
                "Confirm Status Update",
                JOptionPane.YES_NO_OPTION
        );

        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        Connection con = null;

        try {

            con = DBConnection.getConnection();

            if (con == null) {
                JOptionPane.showMessageDialog(
                        this,
                        "Database connection failed!"
                );
                return;
            }

            con.setAutoCommit(false);

            String requestSql =
                    "SELECT Blood_Group, Hospital_Name, Units, "
                    + "Blood_Source, Status "
                    + "FROM BloodRequest "
                    + "WHERE Request_ID=? "
                    + "FOR UPDATE";

            PreparedStatement requestPs =
                    con.prepareStatement(requestSql);

            requestPs.setInt(1, requestId);

            ResultSet requestRs = requestPs.executeQuery();

            String requestBloodGroup = "";
            String hospitalName = "";
            String requestSource = "Stock";
            String databaseStatus = "";
            int requestedUnits = 0;

            if (requestRs.next()) {

                requestBloodGroup =
                        requestRs.getString("Blood_Group");

                hospitalName =
                        requestRs.getString("Hospital_Name");

                requestedUnits =
                        requestRs.getInt("Units");

                requestSource =
                        requestRs.getString("Blood_Source");

                databaseStatus =
                        requestRs.getString("Status");

            } else {
                throw new SQLException("Request not found.");
            }

            requestRs.close();
            requestPs.close();

            if (databaseStatus.equalsIgnoreCase("Completed")) {
                throw new SQLException(
                        "This request is already completed."
                );
            }

            if (databaseStatus.equalsIgnoreCase("Rejected")
                    && newStatus.equalsIgnoreCase("Completed")) {
                throw new SQLException(
                        "Rejected request cannot be completed."
                );
            }

            if (requestSource == null
                    || requestSource.trim().isEmpty()) {
                requestSource = "Stock";
            }

            if (newStatus.equalsIgnoreCase("Completed")) {

                if (requestSource.equalsIgnoreCase("Stock")) {

                    String stockSql =
                            "UPDATE BloodStock "
                            + "SET Units_Available = Units_Available - ?, "
                            + "Last_Updated = CURRENT_TIMESTAMP "
                            + "WHERE UPPER(TRIM(Blood_Group)) = "
                            + "UPPER(TRIM(?)) "
                            + "AND Units_Available >= ?";

                    PreparedStatement stockPs =
                            con.prepareStatement(stockSql);

                    stockPs.setInt(1, requestedUnits);
                    stockPs.setString(2, requestBloodGroup);
                    stockPs.setInt(3, requestedUnits);

                    int stockUpdated = stockPs.executeUpdate();

                    stockPs.close();

                    if (stockUpdated != 1) {
                        throw new SQLException(
                                "Not enough blood in stock for "
                                + requestBloodGroup + ".\n"
                                + "Required Units: " + requestedUnits
                        );
                    }

                } else if (requestSource.equalsIgnoreCase("Donor")) {

                    String assignmentSql =
                            "SELECT rd.Assignment_ID, rd.Donor_ID, "
                            + "rd.Units_Assigned, d.Blood_Group "
                            + "FROM RequestDonor rd "
                            + "JOIN Donor d ON rd.Donor_ID=d.Donor_ID "
                            + "WHERE rd.Request_ID=? "
                            + "AND rd.Assignment_Status='Assigned' "
                            + "ORDER BY rd.Assignment_ID";

                    PreparedStatement assignmentPs =
                            con.prepareStatement(assignmentSql);

                    assignmentPs.setInt(1, requestId);

                    ResultSet assignmentRs =
                            assignmentPs.executeQuery();

                    int totalAssignedUnits = 0;
                    int count = 0;

                    while (assignmentRs.next()) {

                        int assignmentId =
                                assignmentRs.getInt("Assignment_ID");

                        int donorId =
                                assignmentRs.getInt("Donor_ID");

                        int assignedUnits =
                                assignmentRs.getInt("Units_Assigned");

                        String donorBloodGroup =
                                assignmentRs.getString("Blood_Group");

                        if (donorBloodGroup == null
                                || requestBloodGroup == null
                                || !donorBloodGroup.trim().equalsIgnoreCase(
                                        requestBloodGroup.trim())) {

                            assignmentRs.close();
                            assignmentPs.close();

                            throw new SQLException(
                                    "Blood group mismatch!\n"
                                    + "Patient Blood Group: "
                                    + requestBloodGroup
                                    + "\nDonor Blood Group: "
                                    + donorBloodGroup
                            );
                        }

                        String insertSql =
                                "INSERT INTO DonationHistory "
                                + "(Donor_ID, Donation_Date, Units, "
                                + "Hospital_Name, Status) "
                                + "VALUES (?, CURRENT_DATE, ?, ?, 'Completed')";

                        PreparedStatement insertPs =
                                con.prepareStatement(insertSql);

                        insertPs.setInt(1, donorId);
                        insertPs.setInt(2, assignedUnits);
                        insertPs.setString(3, hospitalName);

                        insertPs.executeUpdate();
                        insertPs.close();

                        String assignmentUpdateSql =
                                "UPDATE RequestDonor "
                                + "SET Assignment_Status='Completed' "
                                + "WHERE Assignment_ID=? "
                                + "AND Assignment_Status='Assigned'";

                        PreparedStatement assignmentUpdatePs =
                                con.prepareStatement(assignmentUpdateSql);

                        assignmentUpdatePs.setInt(1, assignmentId);

                        int assignmentUpdated =
                                assignmentUpdatePs.executeUpdate();

                        assignmentUpdatePs.close();

                        if (assignmentUpdated != 1) {
                            assignmentRs.close();
                            assignmentPs.close();

                            throw new SQLException(
                                    "Could not update donor assignment status."
                            );
                        }

                        String donorUpdateSql =
                                "UPDATE Donor "
                                + "SET Availability=0, "
                                + "Next_Eligible_Date=DATE_ADD("
                                + "CURRENT_DATE, INTERVAL 120 DAY) "
                                + "WHERE Donor_ID=?";

                        PreparedStatement donorUpdatePs =
                                con.prepareStatement(donorUpdateSql);

                        donorUpdatePs.setInt(1, donorId);

                        int donorUpdated = donorUpdatePs.executeUpdate();
                        donorUpdatePs.close();

                        if (donorUpdated != 1) {
                            assignmentRs.close();
                            assignmentPs.close();

                            throw new SQLException(
                                    "Could not update donor availability."
                            );
                        }

                        totalAssignedUnits += assignedUnits;
                        count++;
                    }

                    assignmentRs.close();
                    assignmentPs.close();

                    if (count == 0
                            || totalAssignedUnits < requestedUnits) {

                        throw new SQLException(
                                "Not enough assigned donor units.\n"
                                + "Required: " + requestedUnits
                                + "\nAssigned: " + totalAssignedUnits
                        );
                    }

                } else {
                    throw new SQLException(
                            "Invalid Blood Source: " + requestSource
                    );
                }
            }

            String updateSql =
                    "UPDATE BloodRequest "
                    + "SET Status=? "
                    + "WHERE Request_ID=?";

            PreparedStatement updatePs =
                    con.prepareStatement(updateSql);

            updatePs.setString(1, newStatus);
            updatePs.setInt(2, requestId);

            int requestUpdated = updatePs.executeUpdate();

            updatePs.close();

            if (requestUpdated != 1) {
                throw new SQLException(
                        "Could not update request status."
                );
            }

            con.commit();

            JOptionPane.showMessageDialog(
                    this,
                    newStatus.equalsIgnoreCase("Completed")
                    ? "Request completed successfully!\n"
                    + (requestSource.equalsIgnoreCase("Stock")
                            ? "Blood Stock reduced successfully.\n"
                            + "Last Updated time saved."
                            : "Donation History updated successfully.\n"
                            + "Donor cooldown started.")
                    : "Request status updated successfully!"
            );

            loadRequests();

        } catch (Exception e) {

            try {
                if (con != null) {
                    con.rollback();
                }
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }

            JOptionPane.showMessageDialog(
                    this,
                    "Error updating request:\n" + e.getMessage()
            );

        } finally {

            try {
                if (con != null) {
                    con.setAutoCommit(true);
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        new BloodRequests().setVisible(true);
    }
}
