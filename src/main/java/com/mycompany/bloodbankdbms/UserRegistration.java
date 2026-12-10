
package com.mycompany.bloodbankdbms;

import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class UserRegistration extends JFrame {

    JTextField nameField, usernameField, emailField, phoneField;
    JPasswordField passwordField;
    JComboBox<String> countryCodeBox;

    public UserRegistration() {

        setTitle("USER REGISTRATION");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        getContentPane().setBackground(Color.WHITE);

        JLabel header = new JLabel("BLOOD BANK MANAGEMENT SYSTEM", JLabel.CENTER);
        header.setBounds(0, 0, 900, 70);
        header.setOpaque(true);
        header.setBackground(new Color(128, 0, 0));
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Arial", Font.BOLD, 20));
        add(header);

        JLabel title = new JLabel("USER REGISTRATION", JLabel.CENTER);
        title.setBounds(250, 85, 400, 45);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(new Color(128, 0, 0));
        add(title);

        addLabel("Name:", 240, 145);
        nameField = addTextField(390, 145);

        addLabel("Username:", 240, 205);
        usernameField = addTextField(390, 205);

        addLabel("Password:", 240, 265);
        passwordField = new JPasswordField();
        passwordField.setBounds(390, 265, 250, 35);
        add(passwordField);

        addLabel("Email:", 240, 325);
        emailField = addTextField(390, 325);

        addLabel("Phone:", 240, 385);

        countryCodeBox = new JComboBox<String>();
        countryCodeBox.addItem("+880");
        countryCodeBox.addItem("+91");
        countryCodeBox.addItem("+61");
        countryCodeBox.addItem("+1");
        countryCodeBox.addItem("+44");
        countryCodeBox.setBounds(390, 385, 90, 35);
        add(countryCodeBox);

        phoneField = addTextField(490, 385);
        phoneField.setBounds(490, 385, 150, 35);

        JButton registerButton = new JButton("REGISTER");
        registerButton.setBounds(300, 465, 120, 40);
        styleButton(registerButton);
        add(registerButton);

        JButton clearButton = new JButton("CLEAR");
        clearButton.setBounds(440, 465, 100, 40);
        styleButton(clearButton);
        add(clearButton);

        JButton backButton = new JButton("BACK");
        backButton.setBounds(560, 465, 100, 40);
        styleButton(backButton);
        add(backButton);

        registerButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                registerUser();
            }
        });

        clearButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearForm();
            }
        });

        backButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dispose();
            }
        });

        setVisible(true);
    }

    public void addLabel(String text, int x, int y) {
        JLabel label = new JLabel(text);
        label.setBounds(x, y, 140, 30);
        label.setFont(new Font("Arial", Font.BOLD, 16));
        add(label);
    }

    public JTextField addTextField(int x, int y) {
        JTextField field = new JTextField();
        field.setBounds(x, y, 250, 35);
        add(field);
        return field;
    }

    public void styleButton(JButton button) {
        button.setBackground(new Color(180, 0, 0));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setFocusPainted(false);
    }

    public void registerUser() {

        String name = nameField.getText().trim();
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        String email = emailField.getText().trim();
        String countryCode = countryCodeBox.getSelectedItem().toString();
        String phone = phoneField.getText().trim();

        if (name.isEmpty() || username.isEmpty() || password.isEmpty()
                || email.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.");
            return;
        }

        if (!name.matches("[\\p{L}][\\p{L} .'-]*")) {
            JOptionPane.showMessageDialog(this, "Enter a valid name.");
            return;
        }

        if (!username.matches("[A-Za-z0-9_.]{3,30}")) {
            JOptionPane.showMessageDialog(this,
                    "Username must be 3-30 characters.\nOnly letters, numbers, _ and . are allowed.");
            return;
        }

        if (password.length() < 8) {
            JOptionPane.showMessageDialog(this,
                    "Password must contain at least 8 characters.");
            return;
        }

        if (!email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            JOptionPane.showMessageDialog(this, "Enter a valid Email address.");
            return;
        }

        if (!phone.matches("[0-9]+")) {
            JOptionPane.showMessageDialog(this,
                    "Phone number must contain digits only.");
            return;
        }

        int totalDigits = (countryCode.length() - 1) + phone.length();

        if (totalDigits < 7 || totalDigits > 15) {
            JOptionPane.showMessageDialog(this,
                    "Country code and phone number together must contain 7-15 digits.");
            return;
        }

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                JOptionPane.showMessageDialog(this, "Database connection failed!");
                return;
            }

            String checkSql = "SELECT COUNT(*) FROM `User` "
                    + "WHERE Username=? OR Email=? OR (Country_Code=? AND Phone=?)";

            try (PreparedStatement checkPst = con.prepareStatement(checkSql)) {

                checkPst.setString(1, username);
                checkPst.setString(2, email);
                checkPst.setString(3, countryCode);
                checkPst.setString(4, phone);

                try (ResultSet rs = checkPst.executeQuery()) {

                    rs.next();

                    if (rs.getInt(1) > 0) {
                        JOptionPane.showMessageDialog(this,
                                "Username, Email or Phone number already exists!");
                        return;
                    }
                }
            }

            String sql = "INSERT INTO `User` "
                    + "(Name, Username, Password, Email, Phone, Country_Code) "
                    + "VALUES (?, ?, ?, ?, ?, ?)";

            try (PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setString(1, name);
                pst.setString(2, username);
                pst.setString(3, password);
                pst.setString(4, email);
                pst.setString(5, phone);
                pst.setString(6, countryCode);

                pst.executeUpdate();

                JOptionPane.showMessageDialog(this,
                        "User Registered Successfully!");

                clearForm();
            }

        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) {
                JOptionPane.showMessageDialog(this,
                        "Username or Email already exists!");
            } else {
                JOptionPane.showMessageDialog(this, e.getMessage());
            }
        }
    }

    public void clearForm() {
        nameField.setText("");
        usernameField.setText("");
        passwordField.setText("");
        emailField.setText("");
        phoneField.setText("");
        countryCodeBox.setSelectedIndex(0);
    }
}
