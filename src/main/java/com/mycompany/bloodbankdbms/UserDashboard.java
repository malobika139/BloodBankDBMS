package com.mycompany.bloodbankdbms;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class UserDashboard extends JFrame {

    int userId;

    JPanel headerPanel, menuPanel, mainPanel;

    JLabel headerLabel;

    JButton homeButton;
    JButton searchButton;
    JButton requestButton;
    JButton myRequestsButton;
    JButton profileButton;
    JButton logoutButton;

    Cursor cursor;

    UserDashboard(int userId) {

        this.userId = userId;

        setTitle("BLOOD BANK MANAGEMENT SYSTEM");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        getContentPane().setBackground(Color.WHITE);

        cursor = new Cursor(Cursor.HAND_CURSOR);

        headerPanel = new JPanel();
        headerPanel.setBounds(0, 0, 900, 40);
        headerPanel.setBackground(new Color(128, 0, 0));
        headerPanel.setLayout(null);

        headerLabel = new JLabel("BLOOD BANK MANAGEMENT SYSTEM");
        headerLabel.setForeground(Color.WHITE);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 16));
        headerLabel.setBounds(20, 8, 400, 25);
        headerPanel.add(headerLabel);

        add(headerPanel);

        menuPanel = new JPanel();
        menuPanel.setBounds(0, 40, 170, 520);
        menuPanel.setBackground(new Color(120, 0, 0));
        menuPanel.setLayout(null);

        JLabel menuTitle = new JLabel("USER MENU");
        menuTitle.setForeground(Color.WHITE);
        menuTitle.setFont(new Font("Arial", Font.BOLD, 18));
        menuTitle.setBounds(25, 15, 130, 30);
        menuTitle.setHorizontalAlignment(JLabel.CENTER);
        menuPanel.add(menuTitle);

        homeButton = createMenuButton("Home", 65);
        searchButton = createMenuButton("Search Blood", 115);
        requestButton = createMenuButton("Request Blood", 165);
        myRequestsButton = createMenuButton("My Requests", 215);
        profileButton = createMenuButton("My Profile", 265);
        logoutButton = createMenuButton("Logout", 340);

        add(menuPanel);

        mainPanel = new JPanel();
        mainPanel.setBounds(170, 40, 730, 520);
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setLayout(null);

        add(mainPanel);

        // Home Button

        homeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                showHome();
            }
        });

        // Search Blood Button

        searchButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                dispose();

                new SearchBlood(userId);
            }
        });

        // Request Blood Button

        requestButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                dispose();

                new RequestBlood(userId);
            }
        });

        // My Requests Button

        myRequestsButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                dispose();

                new MyRequests(userId);
            }
        });

        // My Profile Button

        profileButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                dispose();

                new MyProfile(userId);
            }
        });

        // Logout Button

        logoutButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                int choice = JOptionPane.showConfirmDialog(
                        UserDashboard.this,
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

        showHome();

        setVisible(true);
    }

    public JButton createMenuButton(String text, int y) {

        JButton button = new JButton(text);

        button.setBounds(15, y, 140, 38);
        button.setBackground(new Color(180, 0, 0));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setCursor(cursor);

        menuPanel.add(button);

        return button;
    }

    public void showHome() {

        mainPanel.removeAll();

        JLabel welcomeLabel = new JLabel("WELCOME TO USER DASHBOARD");
        welcomeLabel.setBounds(40, 35, 650, 40);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 25));
        welcomeLabel.setForeground(new Color(128, 0, 0));
        welcomeLabel.setHorizontalAlignment(JLabel.CENTER);
        mainPanel.add(welcomeLabel);

        JLabel subtitle = new JLabel("Save Blood, Save Life");
        subtitle.setBounds(40, 80, 650, 30);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 18));
        subtitle.setForeground(Color.DARK_GRAY);
        subtitle.setHorizontalAlignment(JLabel.CENTER);
        mainPanel.add(subtitle);

        JPanel welcomeCard = new JPanel();
        welcomeCard.setBounds(65, 130, 600, 95);
        welcomeCard.setBackground(new Color(255, 240, 240));
        welcomeCard.setBorder(new LineBorder(new Color(180, 0, 0), 2));
        welcomeCard.setLayout(null);
        mainPanel.add(welcomeCard);

        JLabel cardTitle = new JLabel("Welcome to Blood Bank!");
        cardTitle.setBounds(20, 15, 560, 30);
        cardTitle.setFont(new Font("Arial", Font.BOLD, 20));
        cardTitle.setForeground(new Color(128, 0, 0));
        cardTitle.setHorizontalAlignment(JLabel.CENTER);
        welcomeCard.add(cardTitle);

        JLabel cardText = new JLabel("Find blood and help save someone's life.");
        cardText.setBounds(20, 50, 560, 25);
        cardText.setFont(new Font("Arial", Font.PLAIN, 15));
        cardText.setHorizontalAlignment(JLabel.CENTER);
        welcomeCard.add(cardText);

        JLabel quickTitle = new JLabel("QUICK ACTIONS");
        quickTitle.setBounds(50, 250, 630, 30);
        quickTitle.setFont(new Font("Arial", Font.BOLD, 19));
        quickTitle.setForeground(new Color(128, 0, 0));
        quickTitle.setHorizontalAlignment(JLabel.CENTER);
        mainPanel.add(quickTitle);

        JButton searchCard = createActionCard("SEARCH BLOOD", 60, 300);
        JButton requestCard = createActionCard("REQUEST BLOOD", 280, 300);
        JButton historyCard = createActionCard("MY REQUESTS", 500, 300);

        // Search Blood Quick Action

        searchCard.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                dispose();

                new SearchBlood(userId);
            }
        });

        // Request Blood Quick Action

        requestCard.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                dispose();

                new RequestBlood(userId);
            }
        });

        // My Requests Quick Action

        historyCard.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                dispose();

                new MyRequests(userId);
            }
        });

        JLabel idLabel = new JLabel("Your User ID: " + userId);
        idLabel.setBounds(50, 430, 630, 30);
        idLabel.setFont(new Font("Arial", Font.BOLD, 16));
        idLabel.setForeground(Color.DARK_GRAY);
        idLabel.setHorizontalAlignment(JLabel.CENTER);
        mainPanel.add(idLabel);

        JLabel footer = new JLabel("Thank you for being a part of our Blood Bank System!");
        footer.setBounds(30, 475, 670, 25);
        footer.setFont(new Font("Arial", Font.ITALIC, 13));
        footer.setForeground(new Color(128, 0, 0));
        footer.setHorizontalAlignment(JLabel.CENTER);
        mainPanel.add(footer);

        mainPanel.revalidate();
        mainPanel.repaint();
    }

    public JButton createActionCard(String text, int x, int y) {

        JButton button = new JButton(text);

        button.setBounds(x, y, 170, 85);
        button.setBackground(new Color(180, 0, 0));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setCursor(cursor);

        mainPanel.add(button);

        return button;
    }

    public void showMessage(String page) {

        JOptionPane.showMessageDialog(
                this,
                page + " page will be connected next."
        );
    }
}