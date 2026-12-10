
package com.mycompany.bloodbankdbms;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JOptionPane;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EditProfile extends JFrame {

    int userId;

    JPanel headerPanel;
    JPanel mainPanel;

    JLabel headerLabel;
    JLabel titleLabel;

    JLabel nameLabel;
    JLabel usernameLabel;
    JLabel emailLabel;
    JLabel countryCodeLabel;
    JLabel phoneLabel;

    JTextField nameField;
    JTextField usernameField;
    JTextField emailField;
    JTextField countryCodeField;
    JTextField phoneField;

    JButton updateButton;
    JButton cancelButton;

    Cursor cursor;

    EditProfile(int userId) {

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

        // Main Panel

        mainPanel = new JPanel();

        mainPanel.setBounds(
                0, 40, 900, 520
        );

        mainPanel.setBackground(
                Color.WHITE
        );

        mainPanel.setLayout(null);

        add(mainPanel);

        // Title

        titleLabel = new JLabel(
                "EDIT PROFILE"
        );

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 25)
        );

        titleLabel.setForeground(
                new Color(150, 0, 0)
        );

        titleLabel.setBounds(
                350, 25, 250, 40
        );

        mainPanel.add(titleLabel);

        // Name

        nameLabel = createLabel(
                "Name:", 90
        );

        nameField = createField(
                90
        );

        // Username

        usernameLabel = createLabel(
                "Username:", 145
        );

        usernameField = createField(
                145
        );

        // Email

        emailLabel = createLabel(
                "Email:", 200
        );

        emailField = createField(
                200
        );

        // Country Code

        countryCodeLabel = createLabel(
                "Country Code:", 255
        );

        countryCodeField = createField(
                255
        );

        // Phone

        phoneLabel = createLabel(
                "Phone:", 310
        );

        phoneField = createField(
                310
        );

        mainPanel.add(nameLabel);
        mainPanel.add(nameField);

        mainPanel.add(usernameLabel);
        mainPanel.add(usernameField);

        mainPanel.add(emailLabel);
        mainPanel.add(emailField);

        mainPanel.add(countryCodeLabel);
        mainPanel.add(countryCodeField);

        mainPanel.add(phoneLabel);
        mainPanel.add(phoneField);

        // Update Button

        updateButton = new JButton(
                "Update Profile"
        );

        updateButton.setBounds(
                300, 390, 150, 40
        );

        updateButton.setBackground(
                new Color(180, 0, 0)
        );

        updateButton.setForeground(
                Color.WHITE
        );

        updateButton.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        updateButton.setFocusPainted(false);

        updateButton.setCursor(cursor);

        mainPanel.add(updateButton);

        // Cancel Button

        cancelButton = new JButton(
                "Cancel"
        );

        cancelButton.setBounds(
                470, 390, 120, 40
        );

        cancelButton.setBackground(
                new Color(120, 0, 0)
        );

        cancelButton.setForeground(
                Color.WHITE
        );

        cancelButton.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        cancelButton.setFocusPainted(false);

        cancelButton.setCursor(cursor);

        mainPanel.add(cancelButton);

        // Load Profile Action

        loadProfile();

        // Update Profile Action

        updateButton.addActionListener(
                new ActionListener() {

            @Override
            public void actionPerformed(
                    ActionEvent e) {

                updateProfile();
            }
        });

        // Cancel Action

        cancelButton.addActionListener(
                new ActionListener() {

            @Override
            public void actionPerformed(
                    ActionEvent e) {

                dispose();

                new MyProfile(userId);
            }
        });

        setVisible(true);
    }

    public JLabel createLabel(
            String text, int y) {

        JLabel label = new JLabel(text);

        label.setBounds(
                250, y, 150, 30
        );

        label.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        label.setForeground(
                new Color(120, 0, 0)
        );

        return label;
    }

    public JTextField createField(
            int y) {

        JTextField field = new JTextField();

        field.setBounds(
                400, y, 250, 35
        );

        field.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        return field;
    }

    // Load Profile

    public void loadProfile() {

        String sql =
                "SELECT Name, Username, Email, Country_Code, Phone "
                + "FROM User WHERE User_ID = ?";

        try (
                Connection con = DBConnection.getConnection()
        ) {

            if (con == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Database connection failed!"
                );

                return;
            }

            try (
                    PreparedStatement pst = con.prepareStatement(sql)
            ) {

                pst.setInt(1, userId);

                try (
                        ResultSet rs = pst.executeQuery()
                ) {

                    if (rs.next()) {

                        nameField.setText(
                                rs.getString("Name")
                        );

                        usernameField.setText(
                                rs.getString("Username")
                        );

                        emailField.setText(
                                rs.getString("Email")
                        );

                        countryCodeField.setText(
                                rs.getString("Country_Code")
                        );

                        phoneField.setText(
                                rs.getString("Phone")
                        );

                    } else {

                        JOptionPane.showMessageDialog(
                                this,
                                "User profile not found!"
                        );

                        dispose();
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

    // Update Profile

    public void updateProfile() {

        String name = nameField.getText().trim();
        String username = usernameField.getText().trim();
        String email = emailField.getText().trim();
        String countryCode = countryCodeField.getText().trim();
        String phone = phoneField.getText().trim();

        // Empty Field Validation

        if (name.isEmpty()
                || username.isEmpty()
                || email.isEmpty()
                || countryCode.isEmpty()
                || phone.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill up all fields!"
            );

            return;
        }

        // Email Validation

        if (!email.matches(
                "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid email address!"
            );

            return;
        }

        // Country Code Validation

        if (!countryCode.matches(
                "^\\+[0-9]{1,4}$")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Country Code must start with + and contain digits.\nExample: +880"
            );

            return;
        }

        // Phone Validation

        if (!phone.matches(
                "^[0-9]{7,15}$")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Phone number must contain 7 to 15 digits!"
            );

            return;
        }

        String checkSql =
                "SELECT User_ID FROM User "
                + "WHERE (Username = ? OR Email = ?) "
                + "AND User_ID <> ?";

        String updateSql =
                "UPDATE User SET Name = ?, Username = ?, "
                + "Email = ?, Country_Code = ?, Phone = ? "
                + "WHERE User_ID = ?";

        try (
                Connection con = DBConnection.getConnection()
        ) {

            if (con == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Database connection failed!"
                );

                return;
            }

            // Check Duplicate Username or Email

            try (
                    PreparedStatement checkPst =
                            con.prepareStatement(checkSql)
            ) {

                checkPst.setString(1, username);
                checkPst.setString(2, email);
                checkPst.setInt(3, userId);

                try (
                        ResultSet rs = checkPst.executeQuery()
                ) {

                    if (rs.next()) {

                        JOptionPane.showMessageDialog(
                                this,
                                "Username or Email already exists!"
                        );

                        return;
                    }
                }
            }

            // Update Database

            try (
                    PreparedStatement pst =
                            con.prepareStatement(updateSql)
            ) {

                pst.setString(1, name);
                pst.setString(2, username);
                pst.setString(3, email);
                pst.setString(4, countryCode);
                pst.setString(5, phone);
                pst.setInt(6, userId);

                int result = pst.executeUpdate();

                if (result > 0) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Profile updated successfully!"
                    );

                    dispose();

                    new MyProfile(userId);

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Profile update failed!"
                    );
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
