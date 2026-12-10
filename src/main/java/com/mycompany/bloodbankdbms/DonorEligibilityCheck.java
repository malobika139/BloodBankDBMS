
package com.mycompany.bloodbankdbms;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;

import java.awt.Color;
import java.awt.Font;
import java.awt.Cursor;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class DonorEligibilityCheck extends JFrame {

    JPanel headerPanel, menuPanel, mainPanel, formPanel;

    JLabel titleLabel, menuLabel, heading;

    JLabel idLabel, nameLabel, ageLabel;
    JLabel genderLabel, bloodLabel;
    JLabel heightLabel, weightLabel;
    JLabel bmiLabel, lastDonationLabel;
    JLabel daysLabel, statusLabel;

    JTextField idField, nameField, ageField;
    JTextField genderField, bloodField;
    JTextField heightField, weightField;
    JTextField bmiField, lastDonationField;
    JTextField daysField, statusField;

    JButton checkButton, clearButton;
    JButton homeButton, profileButton;
    JButton historyButton, eligibilityButton, logoutButton;

    Color headerColor = new Color(128, 0, 0);
    Color sidebarColor = new Color(120, 0, 0);
    Color buttonColor = new Color(180, 0, 0);
    Color backgroundColor = new Color(248, 232, 232);

    int donorId;

    public DonorEligibilityCheck(int donorId) {

        this.donorId = donorId;

        setTitle("Donor Eligibility Check");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        Cursor cursor = new Cursor(Cursor.HAND_CURSOR);

        headerPanel = new JPanel();
        headerPanel.setBounds(0, 0, 900, 40);
        headerPanel.setBackground(headerColor);
        headerPanel.setLayout(null);

        titleLabel = new JLabel("BLOOD BANK MANAGEMENT SYSTEM");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setBounds(20, 8, 350, 25);

        headerPanel.add(titleLabel);
        add(headerPanel);

        menuPanel = new JPanel();
        menuPanel.setBounds(0, 40, 170, 520);
        menuPanel.setBackground(sidebarColor);
        menuPanel.setLayout(null);

        menuLabel = new JLabel("DONOR MENU");
        menuLabel.setForeground(Color.WHITE);
        menuLabel.setFont(new Font("Arial", Font.BOLD, 16));
        menuLabel.setBounds(25, 15, 130, 30);

        menuPanel.add(menuLabel);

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

        mainPanel = new JPanel();
        mainPanel.setBounds(170, 40, 730, 520);
        mainPanel.setBackground(backgroundColor);
        mainPanel.setLayout(null);

        add(mainPanel);

        heading = new JLabel("DONOR ELIGIBILITY CHECK");
        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setForeground(headerColor);
        heading.setBounds(35, 15, 400, 35);

        mainPanel.add(heading);

        formPanel = new JPanel();
        formPanel.setBounds(35, 60, 650, 390);
        formPanel.setBackground(Color.WHITE);
        formPanel.setLayout(null);

        mainPanel.add(formPanel);

        idLabel = new JLabel("Donor ID");
        nameLabel = new JLabel("Full Name");
        ageLabel = new JLabel("Age");
        genderLabel = new JLabel("Gender");
        bloodLabel = new JLabel("Blood Group");
        heightLabel = new JLabel("Height (ft)");
        weightLabel = new JLabel("Weight (kg)");
        bmiLabel = new JLabel("BMI");
        lastDonationLabel = new JLabel("Last Donation");
        daysLabel = new JLabel("Days Since Donation");
        statusLabel = new JLabel("Eligibility Status");

        JLabel labels[] = {
            idLabel,
            nameLabel,
            ageLabel,
            genderLabel,
            bloodLabel,
            heightLabel,
            weightLabel,
            bmiLabel,
            lastDonationLabel,
            daysLabel,
            statusLabel
        };

        int labelY = 10;

        for (JLabel label : labels) {

            label.setFont(new Font("Arial", Font.BOLD, 13));
            label.setForeground(headerColor);
            label.setBounds(20, labelY, 155, 27);

            formPanel.add(label);

            labelY += 33;
        }

        idField = new JTextField();
        nameField = new JTextField();
        ageField = new JTextField();
        genderField = new JTextField();
        bloodField = new JTextField();
        heightField = new JTextField();
        weightField = new JTextField();
        bmiField = new JTextField();
        lastDonationField = new JTextField();
        daysField = new JTextField();
        statusField = new JTextField();

        JTextField fields[] = {
            idField,
            nameField,
            ageField,
            genderField,
            bloodField,
            heightField,
            weightField,
            bmiField,
            lastDonationField,
            daysField,
            statusField
        };

        int fieldY = 10;

        for (JTextField field : fields) {

            field.setBounds(185, fieldY, 250, 27);
            field.setFont(new Font("Arial", Font.PLAIN, 13));
            field.setEditable(false);

            formPanel.add(field);

            fieldY += 33;
        }

        idField.setText(String.valueOf(donorId));

        checkButton = new JButton("CHECK");
        clearButton = new JButton("CLEAR");

        checkButton.setBounds(465, 10, 130, 40);
        clearButton.setBounds(465, 60, 130, 40);

        checkButton.setBackground(buttonColor);
        checkButton.setForeground(Color.WHITE);
        checkButton.setFocusPainted(false);
        checkButton.setCursor(cursor);

        clearButton.setBackground(buttonColor);
        clearButton.setForeground(Color.WHITE);
        clearButton.setFocusPainted(false);
        clearButton.setCursor(cursor);

        formPanel.add(checkButton);
        formPanel.add(clearButton);

        checkButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                loadEligibility();
            }
        });

        clearButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                clearFields();
            }
        });

        homeButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                dispose();

                DonorDashboard dashboard =
                        new DonorDashboard(donorId);

                dashboard.setVisible(true);
            }
        });

        profileButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                dispose();

                DonorMyProfile profile =
                        new DonorMyProfile(donorId);

                profile.setVisible(true);
            }
        });

        historyButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                dispose();

                DonorDonationHistory history =
                        new DonorDonationHistory(donorId);

                history.setVisible(true);
            }
        });

        eligibilityButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                loadEligibility();
            }
        });

        logoutButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                int choice = JOptionPane.showConfirmDialog(
                        DonorEligibilityCheck.this,
                        "Are you sure you want to logout?",
                        "Logout",
                        JOptionPane.YES_NO_OPTION
                );

                if (choice == JOptionPane.YES_OPTION) {

                    Window windows[] = Window.getWindows();

                    for (Window w : windows) {

                        if (w instanceof DonorDashboard) {
                            w.dispose();
                        }
                    }

                    dispose();

                    LoginSelection login = new LoginSelection();
                    login.setVisible(true);
                }
            }
        });

        loadEligibility();

        setVisible(true);
    }

    public void loadEligibility() {

        Connection con = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {

            con = DBConnection.getConnection();

            String sql = "SELECT Donor_ID, Name, Age, Gender, "
                    + "Blood_Group, Height, Weight "
                    + "FROM Donor WHERE Donor_ID=?";

            pst = con.prepareStatement(sql);
            pst.setInt(1, donorId);

            rs = pst.executeQuery();

            if (rs.next()) {

                String name = rs.getString("Name");
                int age = rs.getInt("Age");
                String gender = rs.getString("Gender");
                String bloodGroup = rs.getString("Blood_Group");

                double heightFt = rs.getDouble("Height");
                double weightKg = rs.getDouble("Weight");

                nameField.setText(name);
                ageField.setText(String.valueOf(age));
                genderField.setText(gender);
                bloodField.setText(bloodGroup);
                heightField.setText(String.valueOf(heightFt));
                weightField.setText(String.valueOf(weightKg));

                if (heightFt <= 0 || weightKg <= 0) {

                    bmiField.setText("Invalid");
                    statusField.setText("NOT ELIGIBLE");

                    JOptionPane.showMessageDialog(
                            this,
                            "Height or Weight is invalid."
                    );

                    return;
                }

                double heightMeter = heightFt * 0.3048;

                double bmi = weightKg /
                        (heightMeter * heightMeter);

                bmiField.setText(String.format("%.2f", bmi));

                loadLastDonation(age, bmi);

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Donor information not found."
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to check eligibility: " + e.getMessage()
            );

        } finally {

            try {
                if (rs != null) {
                    rs.close();
                }
            } catch (Exception e) {
            }

            try {
                if (pst != null) {
                    pst.close();
                }
            } catch (Exception e) {
            }

            try {
                if (con != null) {
                    con.close();
                }
            } catch (Exception e) {
            }
        }
    }

    public void loadLastDonation(int age, double bmi) {

        Connection con = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {

            con = DBConnection.getConnection();

            String sql = "SELECT MAX(Donation_Date) AS LastDate "
                    + "FROM DonationHistory "
                    + "WHERE Donor_ID=?";

            pst = con.prepareStatement(sql);
            pst.setInt(1, donorId);

            rs = pst.executeQuery();

            LocalDate lastDate = null;

            if (rs.next()) {

                java.sql.Date date = rs.getDate("LastDate");

                if (date != null) {
                    lastDate = date.toLocalDate();
                }
            }

            LocalDate today = LocalDate.now();

            long daysSince = 0;

            if (lastDate == null) {

                lastDonationField.setText("No previous donation");
                daysField.setText("N/A");

            } else {

                daysSince = ChronoUnit.DAYS.between(
                        lastDate,
                        today
                );

                lastDonationField.setText(lastDate.toString());
                daysField.setText(String.valueOf(daysSince));
            }

            boolean ageOK = age >= 18 && age <= 60;
            boolean bmiOK = bmi >= 18.5 && bmi <= 30;
            boolean donationDateOK =
                    lastDate == null || daysSince >= 56;

            if (ageOK && bmiOK && donationDateOK) {

                statusField.setText("ELIGIBLE");

            } else {

                statusField.setText("NOT ELIGIBLE");
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load donation date: " + e.getMessage()
            );

        } finally {

            try {
                if (rs != null) {
                    rs.close();
                }
            } catch (Exception e) {
            }

            try {
                if (pst != null) {
                    pst.close();
                }
            } catch (Exception e) {
            }

            try {
                if (con != null) {
                    con.close();
                }
            } catch (Exception e) {
            }
        }
    }

    public void clearFields() {

        idField.setText(String.valueOf(donorId));
        nameField.setText("");
        ageField.setText("");
        genderField.setText("");
        bloodField.setText("");
        heightField.setText("");
        weightField.setText("");
        bmiField.setText("");
        lastDonationField.setText("");
        daysField.setText("");
        statusField.setText("");
    }
}
