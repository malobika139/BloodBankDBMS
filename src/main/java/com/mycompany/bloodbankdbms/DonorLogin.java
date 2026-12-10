package com.mycompany.bloodbankdbms;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JOptionPane;

import java.awt.Color;
import java.awt.Font;
import java.awt.Cursor;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.FlowLayout;
import java.awt.Dimension;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DonorLogin extends JFrame {

    JTextField usernameField;
    JPasswordField passwordField;

    Color headerColor = new Color(128, 0, 0);
    Color buttonColor = new Color(180, 0, 0);
    Color backgroundColor = new Color(248, 232, 232);
    Color cardColor = Color.WHITE;

    public DonorLogin() {

        setTitle("Donor Login");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        getContentPane().setBackground(backgroundColor);

        // Header
        JLabel header = new JLabel("BLOOD BANK MANAGEMENT SYSTEM", JLabel.CENTER);
        header.setOpaque(true);
        header.setBackground(headerColor);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Arial", Font.BOLD, 22));
        header.setPreferredSize(new Dimension(900, 65));

        add(header, BorderLayout.NORTH);

        // Main Background
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(backgroundColor);

        // Login Card
        JPanel loginPanel = new JPanel(new BorderLayout(15, 20));
        loginPanel.setBackground(cardColor);
        loginPanel.setPreferredSize(new Dimension(430, 290));
        loginPanel.setBorder(
                javax.swing.BorderFactory.createCompoundBorder(
                        javax.swing.BorderFactory.createLineBorder(
                                new Color(220, 190, 190), 1
                        ),
                        javax.swing.BorderFactory.createEmptyBorder(
                                25, 35, 25, 35
                        )
                )
        );

        // Login Title
        JLabel title = new JLabel("DONOR LOGIN", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setForeground(headerColor);

        // Form Panel
        JPanel formPanel = new JPanel(new GridLayout(2, 1, 10, 12));
        formPanel.setBackground(cardColor);

        // Username Panel
        JPanel usernamePanel = new JPanel(new BorderLayout(8, 5));
        usernamePanel.setBackground(cardColor);

        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setFont(new Font("Arial", Font.BOLD, 14));
        usernameLabel.setForeground(headerColor);

        usernameField = new JTextField();
        usernameField.setPreferredSize(new Dimension(300, 35));
        usernameField.setFont(new Font("Arial", Font.PLAIN, 14));

        usernamePanel.add(usernameLabel, BorderLayout.NORTH);
        usernamePanel.add(usernameField, BorderLayout.CENTER);

        // Password Panel
        JPanel passwordPanel = new JPanel(new BorderLayout(8, 5));
        passwordPanel.setBackground(cardColor);

        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 14));
        passwordLabel.setForeground(headerColor);

        passwordField = new JPasswordField();
        passwordField.setPreferredSize(new Dimension(300, 35));
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));

        passwordPanel.add(passwordLabel, BorderLayout.NORTH);
        passwordPanel.add(passwordField, BorderLayout.CENTER);

        formPanel.add(usernamePanel);
        formPanel.add(passwordPanel);

        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
        buttonPanel.setBackground(cardColor);

        JButton loginButton = new JButton("LOGIN");
        loginButton.setBackground(buttonColor);
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Arial", Font.BOLD, 13));
        loginButton.setPreferredSize(new Dimension(105, 38));
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginButton.setFocusPainted(false);

        JButton registerButton = new JButton("REGISTER");
        registerButton.setBackground(headerColor);
        registerButton.setForeground(Color.WHITE);
        registerButton.setFont(new Font("Arial", Font.BOLD, 13));
        registerButton.setPreferredSize(new Dimension(105, 38));
        registerButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        registerButton.setFocusPainted(false);

        JButton backButton = new JButton("BACK");
        backButton.setBackground(new Color(90, 70, 70));
        backButton.setForeground(Color.WHITE);
        backButton.setFont(new Font("Arial", Font.BOLD, 13));
        backButton.setPreferredSize(new Dimension(105, 38));
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backButton.setFocusPainted(false);

        buttonPanel.add(loginButton);
        buttonPanel.add(registerButton);
        buttonPanel.add(backButton);

        // Add Components to Login Card
        loginPanel.add(title, BorderLayout.NORTH);
        loginPanel.add(formPanel, BorderLayout.CENTER);
        loginPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Center Login Card
        mainPanel.add(loginPanel);

        add(mainPanel, BorderLayout.CENTER);

        // Login Button Action
        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                loginDonor();
            }
        });

        // Register Button Action
        registerButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                new DonorRegistration();
            }
        });

        // Back Button Action
        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    // Donor Login Method
    public void loginDonor() {

        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter Username and Password.");
            return;
        }

        Connection con = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {

            con = DBConnection.getConnection();

            String sql = "SELECT Donor_ID FROM Donor WHERE Username=? AND Password=?";

            pst = con.prepareStatement(sql);
            pst.setString(1, username);
            pst.setString(2, password);

            rs = pst.executeQuery();

            if (rs.next()) {

                int donorId = rs.getInt("Donor_ID");

                JOptionPane.showMessageDialog(this,
                        "Donor Login Successful!");

                dispose();
                new DonorDashboard(donorId);

            } else {

                JOptionPane.showMessageDialog(this,
                        "Invalid Username or Password!");
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(this,
                    "Database Error: " + e.getMessage());

        } finally {

            try {
                if (rs != null) {
                    rs.close();
                }
                if (pst != null) {
                    pst.close();
                }
                if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
            }
        }
    }
}