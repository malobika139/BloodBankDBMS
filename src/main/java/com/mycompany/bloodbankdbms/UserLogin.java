
package com.mycompany.bloodbankdbms;

import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class UserLogin extends JFrame {

    JTextField usernameField;
    JPasswordField passwordField;

    public UserLogin() {

        setTitle("USER LOGIN");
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

        JLabel title = new JLabel("USER LOGIN", JLabel.CENTER);
        title.setBounds(250, 110, 400, 50);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(new Color(128, 0, 0));
        add(title);

        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(280, 210, 120, 30);
        usernameLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setBounds(400, 210, 220, 35);
        add(usernameField);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(280, 275, 120, 30);
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(400, 275, 220, 35);
        add(passwordField);

        JButton loginButton = new JButton("LOGIN");
        loginButton.setBounds(400, 350, 100, 40);
        loginButton.setBackground(new Color(180, 0, 0));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Arial", Font.BOLD, 14));
        add(loginButton);

        JButton backButton = new JButton("BACK");
        backButton.setBounds(520, 350, 100, 40);
        backButton.setBackground(new Color(120, 0, 0));
        backButton.setForeground(Color.WHITE);
        backButton.setFont(new Font("Arial", Font.BOLD, 14));
        add(backButton);

        loginButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                loginUser();
            }
        });

        backButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dispose();
            }
        });

        setVisible(true);
    }

    public void loginUser() {

        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Username and Password.");
            return;
        }

        String sql = "SELECT User_ID FROM `User` WHERE Username=? AND Password=?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                JOptionPane.showMessageDialog(this, "Database connection failed!");
                return;
            }

            try (PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setString(1, username);
                pst.setString(2, password);

                try (ResultSet rs = pst.executeQuery()) {

                    if (rs.next()) {

                        int userId = rs.getInt("User_ID");

                        JOptionPane.showMessageDialog(this, "User Login Successful!");

                        dispose();

                        new UserDashboard(userId);

                    } else {
                        JOptionPane.showMessageDialog(this, "Invalid Username or Password!");
                    }
                }
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
}
