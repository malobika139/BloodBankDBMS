
package com.mycompany.bloodbankdbms;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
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

public class MyProfile extends JFrame {

    int userId;

    JPanel headerPanel;
    JPanel menuPanel;
    JPanel mainPanel;
    JPanel profilePanel;

    JLabel headerLabel;
    JLabel menuLabel;
    JLabel titleLabel;

    JLabel userIdLabel;
    JLabel nameLabel;
    JLabel usernameLabel;
    JLabel emailLabel;
    JLabel countryCodeLabel;
    JLabel phoneLabel;

    JLabel userIdValue;
    JLabel nameValue;
    JLabel usernameValue;
    JLabel emailValue;
    JLabel countryCodeValue;
    JLabel phoneValue;

    JButton homeButton;
    JButton searchMenuButton;
    JButton requestButton;
    JButton myRequestsButton;
    JButton profileButton;
    JButton logoutButton;
    JButton editButton;

    Cursor cursor;

    MyProfile(int userId) {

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

        // Title

        titleLabel = new JLabel(
                "MY PROFILE"
        );

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 25)
        );

        titleLabel.setForeground(
                new Color(150, 0, 0)
        );

        titleLabel.setBounds(
                270, 20, 250, 40
        );

        mainPanel.add(titleLabel);

        // Profile Panel

        profilePanel = new JPanel();

        profilePanel.setBounds(
                100, 90, 530, 300
        );

        profilePanel.setBackground(
                new Color(245, 245, 245)
        );

        profilePanel.setLayout(null);

        mainPanel.add(profilePanel);

        // User ID

        userIdLabel = createInfoLabel(
                "User ID:", 30
        );

        userIdValue = createValueLabel(
                "", 30
        );

        // Name

        nameLabel = createInfoLabel(
                "Name:", 75
        );

        nameValue = createValueLabel(
                "", 75
        );

        // Username

        usernameLabel = createInfoLabel(
                "Username:", 120
        );

        usernameValue = createValueLabel(
                "", 120
        );

        // Email

        emailLabel = createInfoLabel(
                "Email:", 165
        );

        emailValue = createValueLabel(
                "", 165
        );

        // Country Code

        countryCodeLabel = createInfoLabel(
                "Country Code:", 210
        );

        countryCodeValue = createValueLabel(
                "", 210
        );

        // Phone

        phoneLabel = createInfoLabel(
                "Phone:", 255
        );

        phoneValue = createValueLabel(
                "", 255
        );

        profilePanel.add(userIdLabel);
        profilePanel.add(userIdValue);

        profilePanel.add(nameLabel);
        profilePanel.add(nameValue);

        profilePanel.add(usernameLabel);
        profilePanel.add(usernameValue);

        profilePanel.add(emailLabel);
        profilePanel.add(emailValue);

        profilePanel.add(countryCodeLabel);
        profilePanel.add(countryCodeValue);

        profilePanel.add(phoneLabel);
        profilePanel.add(phoneValue);

        // Edit Profile Button

        editButton = new JButton(
                "Edit Profile"
        );

        editButton.setBounds(
                290, 420, 150, 40
        );

        editButton.setBackground(
                new Color(180, 0, 0)
        );

        editButton.setForeground(
                Color.WHITE
        );

        editButton.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        editButton.setFocusPainted(false);

        editButton.setCursor(cursor);

        mainPanel.add(editButton);

        // Edit Action

        editButton.addActionListener(
                new ActionListener() {

            @Override
            public void actionPerformed(
                    ActionEvent e) {

                dispose();

                new EditProfile(userId);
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

                dispose();

                new RequestBlood(userId);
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

                loadProfile();
            }
        });

        // Logout Action

        logoutButton.addActionListener(
                new ActionListener() {

            @Override
            public void actionPerformed(
                    ActionEvent e) {

                int choice = JOptionPane.showConfirmDialog(
                        MyProfile.this,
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

        loadProfile();

        setVisible(true);
    }

    public JLabel createInfoLabel(
            String text, int y) {

        JLabel label = new JLabel(text);

        label.setBounds(
                30, y, 150, 30
        );

        label.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        label.setForeground(
                new Color(120, 0, 0)
        );

        return label;
    }

    public JLabel createValueLabel(
            String text, int y) {

        JLabel label = new JLabel(text);

        label.setBounds(
                190, y, 310, 30
        );

        label.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        label.setForeground(
                Color.BLACK
        );

        return label;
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

    public void loadProfile() {

        String sql =
                "SELECT User_ID, Name, Username, Email, "
                + "Country_Code, Phone "
                + "FROM User "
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

            try (
                    PreparedStatement pst = con.prepareStatement(sql)
            ) {

                pst.setInt(1, userId);

                try (
                        ResultSet rs = pst.executeQuery()
                ) {

                    if (rs.next()) {

                        userIdValue.setText(
                                rs.getString("User_ID")
                        );

                        nameValue.setText(
                                rs.getString("Name")
                        );

                        usernameValue.setText(
                                rs.getString("Username")
                        );

                        emailValue.setText(
                                rs.getString("Email")
                        );

                        countryCodeValue.setText(
                                rs.getString("Country_Code")
                        );

                        phoneValue.setText(
                                rs.getString("Phone")
                        );

                    } else {

                        JOptionPane.showMessageDialog(
                                this,
                                "User profile not found!"
                        );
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
}
