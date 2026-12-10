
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

public class DonorDashboard extends JFrame {

    JPanel headerPanel, menuPanel, mainPanel;

    JLabel headerLabel, menuLabel;

    JButton homeButton, profileButton;
    JButton historyButton, eligibilityButton, logoutButton;

    Cursor cursor;

    int donorId;
    String donorName, bloodGroup;

    Color headerColor = new Color(128, 0, 0);
    Color sidebarColor = new Color(120, 0, 0);
    Color buttonColor = new Color(180, 0, 0);
    Color backgroundColor = new Color(248, 232, 232);

    public DonorDashboard(int donorId) {

        this.donorId = donorId;

        setTitle("BLOOD BANK MANAGEMENT SYSTEM");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        cursor = new Cursor(Cursor.HAND_CURSOR);

        // Header Panel
        headerPanel = new JPanel();
        headerPanel.setBounds(0, 0, 900, 40);
        headerPanel.setBackground(headerColor);
        headerPanel.setLayout(null);

        headerLabel = new JLabel(
                "BLOOD BANK MANAGEMENT SYSTEM"
        );

        headerLabel.setForeground(Color.WHITE);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 16));
        headerLabel.setBounds(20, 8, 350, 25);

        headerPanel.add(headerLabel);
        add(headerPanel);

        // Menu Panel
        menuPanel = new JPanel();
        menuPanel.setBounds(0, 40, 170, 520);
        menuPanel.setBackground(sidebarColor);
        menuPanel.setLayout(null);

        menuLabel = new JLabel("DONOR MENU");
        menuLabel.setForeground(Color.WHITE);
        menuLabel.setFont(new Font("Arial", Font.BOLD, 16));
        menuLabel.setBounds(25, 15, 130, 30);

        menuPanel.add(menuLabel);

        // Sidebar Buttons
        homeButton = new JButton("Home");
        profileButton = new JButton("My Profile");
        historyButton = new JButton("Donation History");
        eligibilityButton = new JButton("Eligibility Check");
        logoutButton = new JButton("Logout");

        JButton buttons[] = {
            homeButton,
            profileButton,
            historyButton,
            eligibilityButton,
            logoutButton
        };

        int y = 65;

        for (JButton b : buttons) {

            b.setBounds(15, y, 140, 38);
            b.setBackground(buttonColor);
            b.setForeground(Color.WHITE);
            b.setFocusPainted(false);
            b.setCursor(cursor);

            menuPanel.add(b);

            y += 55;
        }

        add(menuPanel);

        // Main Panel
        mainPanel = new JPanel();
        mainPanel.setBounds(170, 40, 730, 520);
        mainPanel.setBackground(backgroundColor);
        mainPanel.setLayout(null);

        add(mainPanel);

        showHome();

        // Home Button
        homeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                showHome();
            }
        });

        // My Profile Button
        profileButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                dispose();

                DonorMyProfile profile =
                        new DonorMyProfile(donorId);

                profile.setVisible(true);
            }
        });

        // Donation History Button
        historyButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                dispose();

                DonorDonationHistory history =
                        new DonorDonationHistory(donorId);

                history.setVisible(true);
            }
        });

        // Eligibility Check Button
        eligibilityButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                dispose();

                DonorEligibilityCheck eligibility =
                        new DonorEligibilityCheck(donorId);

                eligibility.setVisible(true);
            }
        });

        // Logout Button
        logoutButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                int choice = JOptionPane.showConfirmDialog(
                        DonorDashboard.this,
                        "Are you sure you want to logout?",
                        "Logout",
                        JOptionPane.YES_NO_OPTION
                );

                if (choice == JOptionPane.YES_OPTION) {

                    dispose();

                    LoginSelection login =
                            new LoginSelection();

                    login.setVisible(true);
                }
            }
        });

        setVisible(true);
    }

    // Home Page
    public void showHome() {

        mainPanel.removeAll();

        // Welcome Label
        JLabel welcomeLabel = new JLabel("WELCOME, DONOR!");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 24));
        welcomeLabel.setForeground(headerColor);
        welcomeLabel.setBounds(35, 25, 400, 35);

        mainPanel.add(welcomeLabel);

        // Subtitle
        JLabel subtitleLabel = new JLabel(
                "Thank you for being a part of saving lives."
        );

        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 15));
        subtitleLabel.setForeground(Color.DARK_GRAY);
        subtitleLabel.setBounds(35, 65, 500, 25);

        mainPanel.add(subtitleLabel);

        // Donor Name Card
        JPanel donorCard = new JPanel();
        donorCard.setBounds(35, 125, 280, 130);
        donorCard.setBackground(Color.WHITE);
        donorCard.setLayout(null);

        JLabel nameTitle = new JLabel("DONOR NAME");
        nameTitle.setFont(new Font("Arial", Font.BOLD, 15));
        nameTitle.setForeground(headerColor);
        nameTitle.setBounds(20, 20, 220, 25);

        donorCard.add(nameTitle);

        JLabel nameLabel = new JLabel("Loading...");
        nameLabel.setFont(new Font("Arial", Font.BOLD, 20));
        nameLabel.setBounds(20, 55, 240, 35);

        donorCard.add(nameLabel);

        mainPanel.add(donorCard);

        // Blood Group Card
        JPanel bloodCard = new JPanel();
        bloodCard.setBounds(340, 125, 280, 130);
        bloodCard.setBackground(Color.WHITE);
        bloodCard.setLayout(null);

        JLabel bloodTitle = new JLabel("BLOOD GROUP");
        bloodTitle.setFont(new Font("Arial", Font.BOLD, 15));
        bloodTitle.setForeground(headerColor);
        bloodTitle.setBounds(20, 20, 220, 25);

        bloodCard.add(bloodTitle);

        JLabel bloodLabel = new JLabel("Loading...");
        bloodLabel.setFont(new Font("Arial", Font.BOLD, 28));
        bloodLabel.setForeground(buttonColor);
        bloodLabel.setBounds(20, 55, 240, 40);

        bloodCard.add(bloodLabel);

        mainPanel.add(bloodCard);

        // Load Donor Information
        loadDonorInfo(nameLabel, bloodLabel);

        // Information Card
        JPanel informationCard = new JPanel();
        informationCard.setBounds(35, 285, 585, 145);
        informationCard.setBackground(Color.WHITE);
        informationCard.setLayout(null);

        JLabel informationTitle = new JLabel(
                "BE A HERO, SAVE A LIFE"
        );

        informationTitle.setFont(
                new Font("Arial", Font.BOLD, 18)
        );

        informationTitle.setForeground(headerColor);
        informationTitle.setBounds(20, 15, 350, 30);

        informationCard.add(informationTitle);

        JLabel informationLabel = new JLabel(
                "<html>Donate blood, save lives.<br>"
                + "Your one donation can make a difference "
                + "to someone in need.<br>"
                + "Thank you for being a blood donor.</html>"
        );

        informationLabel.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        informationLabel.setBounds(20, 55, 540, 75);

        informationCard.add(informationLabel);

        mainPanel.add(informationCard);

        // Footer
        JLabel footerLabel = new JLabel(
                "Every drop of blood is precious. Be someone's hope."
        );

        footerLabel.setFont(
                new Font("Arial", Font.ITALIC, 14)
        );

        footerLabel.setForeground(headerColor);
        footerLabel.setBounds(35, 455, 585, 30);

        mainPanel.add(footerLabel);

        mainPanel.revalidate();
        mainPanel.repaint();
    }

    // Load Donor Information from Database
    public void loadDonorInfo(
            JLabel nameLabel,
            JLabel bloodLabel) {

        Connection con = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {

            con = DBConnection.getConnection();

            String sql = "SELECT Name, Blood_Group "
                    + "FROM Donor WHERE Donor_ID=?";

            pst = con.prepareStatement(sql);
            pst.setInt(1, donorId);

            rs = pst.executeQuery();

            if (rs.next()) {

                donorName = rs.getString("Name");
                bloodGroup = rs.getString("Blood_Group");

                nameLabel.setText(donorName);
                bloodLabel.setText(bloodGroup);

            } else {

                nameLabel.setText("Donor not found");
                bloodLabel.setText("N/A");
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load donor information.\n"
                    + e.getMessage()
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
                    con.close();
                }

            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

   
    public void showMessage(String page) {

        JOptionPane.showMessageDialog(
                this,
                page + " page will be added later."
        );
    }
}
