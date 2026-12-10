package com.mycompany.bloodbankdbms;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;

import com.toedter.calendar.JDateChooser;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Date;

public class RequestBlood extends JFrame {

    int userId;

    JPanel headerPanel;
    JPanel menuPanel;
    JPanel mainPanel;

    JLabel headerLabel;
    JLabel menuLabel;
    JLabel titleLabel;

    JLabel patientNameLabel;
    JLabel bloodGroupLabel;
    JLabel unitsLabel;
    JLabel requiredDateLabel;
    JLabel hospitalNameLabel;
    JLabel contactNumberLabel;

    JTextField patientNameField;
    JTextField unitsField;
    JTextField hospitalNameField;
    JTextField contactNumberField;

    JDateChooser requiredDateChooser;

    JComboBox<String> bloodGroupBox;

    JButton homeButton;
    JButton searchMenuButton;
    JButton requestButton;
    JButton myRequestsButton;
    JButton profileButton;
    JButton logoutButton;

    JButton submitButton;
    JButton clearButton;
    JButton backButton;

    Cursor cursor;

    RequestBlood(int userId) {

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
                "REQUEST BLOOD"
        );

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 25)
        );

        titleLabel.setForeground(
                new Color(150, 0, 0)
        );

        titleLabel.setBounds(
                240, 20, 300, 40
        );

        mainPanel.add(titleLabel);

        // Patient Name

        patientNameLabel = createLabel(
                "Patient Name:", 50, 85
        );

        patientNameField = createTextField(
                220, 85
        );

        mainPanel.add(patientNameLabel);

        mainPanel.add(patientNameField);

        // Blood Group

        bloodGroupLabel = createLabel(
                "Blood Group:", 50, 140
        );

        String groups[] = {
            "Select",
            "A+",
            "A-",
            "B+",
            "B-",
            "AB+",
            "AB-",
            "O+",
            "O-"
        };

        bloodGroupBox = new JComboBox<>(groups);

        bloodGroupBox.setBounds(
                220, 140, 440, 35
        );

        mainPanel.add(bloodGroupLabel);

        mainPanel.add(bloodGroupBox);

        // Units

        unitsLabel = createLabel(
                "Required Units:", 50, 195
        );

        unitsField = createTextField(
                220, 195
        );

        mainPanel.add(unitsLabel);

        mainPanel.add(unitsField);

        // Required Date

        requiredDateLabel = createLabel(
                "Required Date:", 50, 250
        );

        requiredDateChooser = new JDateChooser();

        requiredDateChooser.setBounds(
                220, 250, 440, 35
        );

        requiredDateChooser.setDateFormatString(
                "yyyy-MM-dd"
        );

        requiredDateChooser.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        mainPanel.add(requiredDateLabel);

        mainPanel.add(requiredDateChooser);

        // Hospital Name

        hospitalNameLabel = createLabel(
                "Hospital Name:", 50, 305
        );

        hospitalNameField = createTextField(
                220, 305
        );

        mainPanel.add(hospitalNameLabel);

        mainPanel.add(hospitalNameField);

        // Contact Number

        contactNumberLabel = createLabel(
                "Contact Number:", 50, 360
        );

        contactNumberField = createTextField(
                220, 360
        );

        mainPanel.add(contactNumberLabel);

        mainPanel.add(contactNumberField);

        // Submit Button

        submitButton = new JButton(
                "Submit Request"
        );

        submitButton.setBounds(
                220, 425, 160, 40
        );

        submitButton.setBackground(
                new Color(180, 0, 0)
        );

        submitButton.setForeground(
                Color.WHITE
        );

        submitButton.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        submitButton.setFocusPainted(false);

        submitButton.setCursor(cursor);

        mainPanel.add(submitButton);

        // Clear Button

        clearButton = new JButton(
                "Clear"
        );

        clearButton.setBounds(
                400, 425, 120, 40
        );

        clearButton.setBackground(
                new Color(180, 0, 0)
        );

        clearButton.setForeground(
                Color.WHITE
        );

        clearButton.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        clearButton.setFocusPainted(false);

        clearButton.setCursor(cursor);

        mainPanel.add(clearButton);

        // Back Button

        backButton = new JButton(
                "Back"
        );

        backButton.setBounds(
                530, 425, 120, 40
        );

        backButton.setBackground(
                new Color(180, 0, 0)
        );

        backButton.setForeground(
                Color.WHITE
        );

        backButton.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        backButton.setFocusPainted(false);

        backButton.setCursor(cursor);

        mainPanel.add(backButton);

        // Submit Action

        submitButton.addActionListener(
                new ActionListener() {

            @Override
            public void actionPerformed(
                    ActionEvent e) {

                submitRequest();
            }
        });

        // Clear Action

        clearButton.addActionListener(
                new ActionListener() {

            @Override
            public void actionPerformed(
                    ActionEvent e) {

                clearFields();
            }
        });

        // Back Action

        backButton.addActionListener(
                new ActionListener() {

            @Override
            public void actionPerformed(
                    ActionEvent e) {

                dispose();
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

                JOptionPane.showMessageDialog(
                        RequestBlood.this,
                        "You are already on Request Blood page."
                );
            }
        });

        // My Requests Action

        myRequestsButton.addActionListener(
                new ActionListener() {

            @Override
            public void actionPerformed(
                    ActionEvent e) {

                dispose();

                new MyRequests(userId);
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
                        RequestBlood.this,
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

    public JLabel createLabel(
            String text, int x, int y) {

        JLabel label = new JLabel(text);

        label.setFont(
                new Font("Arial", Font.BOLD, 15)
        );

        label.setBounds(
                x, y, 160, 35
        );

        return label;
    }

    public JTextField createTextField(
            int x, int y) {

        JTextField field = new JTextField();

        field.setBounds(
                x, y, 440, 35
        );

        field.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        return field;
    }

    public void clearFields() {

        patientNameField.setText("");

        bloodGroupBox.setSelectedIndex(0);

        unitsField.setText("");

        requiredDateChooser.setDate(null);

        hospitalNameField.setText("");

        contactNumberField.setText("");
    }

    public void submitRequest() {

        String patientName =
                patientNameField.getText().trim();

        String bloodGroup =
                bloodGroupBox.getSelectedItem().toString();

        String unitsText =
                unitsField.getText().trim();

        String hospitalName =
                hospitalNameField.getText().trim();

        String contactNumber =
                contactNumberField.getText().trim();

        java.util.Date selectedDate =
                requiredDateChooser.getDate();

        if (patientName.isEmpty()
                || bloodGroup.equals("Select")
                || unitsText.isEmpty()
                || selectedDate == null
                || hospitalName.isEmpty()
                || contactNumber.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all fields!"
            );

            return;
        }

        int units;

        try {

            units = Integer.parseInt(unitsText);

            if (units <= 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Units must be greater than zero!"
                );

                return;
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid number of units!"
            );

            return;
        }

        Date requiredDate =
                new Date(selectedDate.getTime());

        String sql =
                "INSERT INTO BloodRequest "
                + "(User_ID, Patient_Name, Blood_Group, Units, "
                + "Required_Date, Hospital_Name, Contact_Number) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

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

            pst.setString(2, patientName);

            pst.setString(3, bloodGroup);

            pst.setInt(4, units);

            pst.setDate(5, requiredDate);

            pst.setString(6, hospitalName);

            pst.setString(7, contactNumber);

            int result = pst.executeUpdate();

            pst.close();

            con.close();

            if (result > 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Blood request submitted successfully!\nStatus: Pending"
                );

                clearFields();
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage()
            );
        }
    }
}