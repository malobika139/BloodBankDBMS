
package com.mycompany.bloodbankdbms;

import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class AdminLogin extends JFrame {

    JTextField usernameField;
    JPasswordField passwordField;

    public AdminLogin() {

        setTitle("ADMIN LOGIN");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        getContentPane().setBackground(new Color(245, 239, 228));

        JLabel header = new JLabel("BLOOD BANK MANAGEMENT SYSTEM", JLabel.CENTER);
        header.setBounds(0, 0, 900, 70);
        header.setOpaque(true);
        header.setBackground(new Color(92, 20, 20));
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Arial", Font.BOLD, 20));
        add(header);

        JPanel loginPanel = new JPanel();
        loginPanel.setBounds(220, 110, 460, 390);
        loginPanel.setBackground(new Color(255, 252, 245));
        loginPanel.setLayout(null);
        loginPanel.setBorder(BorderFactory.createLineBorder(new Color(190, 160, 130), 2));
        add(loginPanel);

        JLabel title = new JLabel("ADMIN LOGIN", JLabel.CENTER);
        title.setBounds(30, 25, 400, 50);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(new Color(92, 20, 20));
        loginPanel.add(title);

        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(55, 120, 120, 30);
        usernameLabel.setFont(new Font("Arial", Font.BOLD, 16));
        usernameLabel.setForeground(new Color(70, 50, 40));
        loginPanel.add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setBounds(175, 120, 220, 35);
        loginPanel.add(usernameField);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(55, 185, 120, 30);
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 16));
        passwordLabel.setForeground(new Color(70, 50, 40));
        loginPanel.add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(175, 185, 220, 35);
        loginPanel.add(passwordField);

        JButton loginButton = new JButton("LOGIN");
        loginButton.setBounds(175, 265, 100, 40);
        loginButton.setBackground(new Color(150, 25, 25));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Arial", Font.BOLD, 14));
        loginPanel.add(loginButton);

        JButton backButton = new JButton("BACK");
        backButton.setBounds(295, 265, 100, 40);
        backButton.setBackground(new Color(75, 75, 75));
        backButton.setForeground(Color.WHITE);
        backButton.setFont(new Font("Arial", Font.BOLD, 14));
        loginPanel.add(backButton);

        loginButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                loginAdmin();
            }
        });

        backButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dispose();
            }
        });

        setVisible(true);
    }

    public void loginAdmin() {

        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Username and Password.");
            return;
        }

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) {
                JOptionPane.showMessageDialog(this, "Database connection failed!");
                return;
            }

            String sql = "SELECT * FROM Admin WHERE Username=? AND Password=?";

            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, username);
            pst.setString(2, password);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "Admin Login Successful!");
                dispose();

                AdminDashboard dashboard = new AdminDashboard();
                dashboard.setVisible(true);

            } else {
                JOptionPane.showMessageDialog(this, "Invalid Username or Password!");
            }

            rs.close();
            pst.close();
            con.close();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
}
