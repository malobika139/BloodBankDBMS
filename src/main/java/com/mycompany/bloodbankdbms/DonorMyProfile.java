
package com.mycompany.bloodbankdbms;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JScrollPane;

import java.awt.Color;
import java.awt.Font;
import java.awt.Cursor;
import java.awt.Window;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Date;

public class DonorMyProfile extends JFrame {

    JPanel headerPanel, menuPanel, mainPanel, profileCard;

    JLabel titleLabel, menuLabel, heading;

    JButton homeButton, profileButton;
    JButton historyButton, eligibilityButton, logoutButton;

    JLabel labels[], values[];

    JTextField fields[];

    Color headerColor = new Color(128, 0, 0);
    Color sidebarColor = new Color(120, 0, 0);
    Color buttonColor = new Color(180, 0, 0);
    Color backgroundColor = new Color(248, 232, 232);

    int donorId;

    DonorMyProfile(int donorId) {

        this.donorId = donorId;

        setTitle("My Donor Profile");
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

        showProfilePage();

        homeButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                new DonorDashboard(donorId);
                dispose();
            }
        });

        profileButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                showProfilePage();
            }
        });

        historyButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                new DonorDonationHistory(donorId);
                dispose();
            }
        });

        eligibilityButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                new DonorEligibilityCheck(donorId);
                dispose();
            }
        });

        logoutButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                int choice = JOptionPane.showConfirmDialog(
                        DonorMyProfile.this,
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

        setVisible(true);
    }

    public void showProfilePage() {

        mainPanel.removeAll();

        heading = new JLabel("MY PROFILE");
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setForeground(headerColor);
        heading.setBounds(35, 15, 300, 40);

        mainPanel.add(heading);

        profileCard = new JPanel();
        profileCard.setBounds(35, 65, 650, 405);
        profileCard.setBackground(Color.WHITE);
        profileCard.setLayout(null);

        mainPanel.add(profileCard);

        labels = new JLabel[]{
            new JLabel("Donor ID"),
            new JLabel("Full Name"),
            new JLabel("Username"),
            new JLabel("Blood Group"),
            new JLabel("Age"),
            new JLabel("Gender"),
            new JLabel("Phone"),
            new JLabel("Address"),
            new JLabel("Height"),
            new JLabel("Weight"),
            new JLabel("Next Eligible Date")
        };

        values = new JLabel[]{
            new JLabel(),
            new JLabel(),
            new JLabel(),
            new JLabel(),
            new JLabel(),
            new JLabel(),
            new JLabel(),
            new JLabel(),
            new JLabel(),
            new JLabel(),
            new JLabel()
        };

        int rowY = 10;

        for (int i = 0; i < labels.length; i++) {

            labels[i].setFont(new Font("Arial", Font.BOLD, 14));
            labels[i].setForeground(headerColor);
            labels[i].setBounds(25, rowY, 150, 30);

            values[i].setFont(new Font("Arial", Font.PLAIN, 14));
            values[i].setForeground(Color.DARK_GRAY);
            values[i].setBounds(180, rowY, 440, 30);

            profileCard.add(labels[i]);
            profileCard.add(values[i]);

            rowY += 34;
        }

        loadProfile(values);

        JButton editButton = new JButton("Edit Profile");

        editButton.setBounds(35, 480, 150, 35);
        editButton.setBackground(buttonColor);
        editButton.setForeground(Color.WHITE);
        editButton.setFocusPainted(false);
        editButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        mainPanel.add(editButton);

        editButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                showEditForm();
            }
        });

        mainPanel.revalidate();
        mainPanel.repaint();
    }

    public void showEditForm() {

        mainPanel.removeAll();

        heading = new JLabel("EDIT PROFILE");
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setForeground(headerColor);
        heading.setBounds(35, 10, 300, 40);

        mainPanel.add(heading);

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(10, 2, 10, 8));
        formPanel.setBackground(Color.WHITE);

        String fieldNames[] = {
            "Country Code",
            "Phone Number",
            "Height (ft)",
            "Weight (kg)",
            "House / Road",
            "Area",
            "City",
            "District",
            "Postal Code",
            "Country"
        };

        fields = new JTextField[10];

        for (int i = 0; i < fieldNames.length; i++) {

            JLabel label = new JLabel(fieldNames[i]);
            label.setFont(new Font("Arial", Font.BOLD, 14));
            label.setForeground(headerColor);

            fields[i] = new JTextField();
            fields[i].setFont(new Font("Arial", Font.PLAIN, 14));

            formPanel.add(label);
            formPanel.add(fields[i]);
        }

        JScrollPane scrollPane = new JScrollPane(formPanel);
        scrollPane.setBounds(35, 60, 650, 380);

        mainPanel.add(scrollPane);

        loadEditFields();

        JButton saveButton = new JButton("Save Changes");
        saveButton.setBounds(35, 455, 150, 38);
        saveButton.setBackground(buttonColor);
        saveButton.setForeground(Color.WHITE);
        saveButton.setFocusPainted(false);

        JButton cancelButton = new JButton("Cancel");
        cancelButton.setBounds(200, 455, 120, 38);
        cancelButton.setBackground(Color.GRAY);
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setFocusPainted(false);

        mainPanel.add(saveButton);
        mainPanel.add(cancelButton);

        saveButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                updateProfile();
            }
        });

        cancelButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                showProfilePage();
            }
        });

        mainPanel.revalidate();
        mainPanel.repaint();
    }

    public void loadEditFields() {

        Connection con = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {

            con = DBConnection.getConnection();

            String sql = "SELECT * FROM Donor WHERE Donor_ID=?";

            pst = con.prepareStatement(sql);
            pst.setInt(1, donorId);

            rs = pst.executeQuery();

            if (rs.next()) {

                fields[0].setText(rs.getString("Country_Code"));
                fields[1].setText(rs.getString("Phone"));
                fields[2].setText(rs.getString("Height"));
                fields[3].setText(rs.getString("Weight"));
                fields[4].setText(rs.getString("House_Road"));
                fields[5].setText(rs.getString("Area"));
                fields[6].setText(rs.getString("City"));
                fields[7].setText(rs.getString("District"));
                fields[8].setText(rs.getString("Postal_Code"));
                fields[9].setText(rs.getString("Country"));
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load edit information: " + e.getMessage()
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

    public void updateProfile() {

        try {

            String countryCode = fields[0].getText().trim();
            String phone = fields[1].getText().trim();

            double height = Double.parseDouble(fields[2].getText().trim());
            double weight = Double.parseDouble(fields[3].getText().trim());

            String house = fields[4].getText().trim();
            String area = fields[5].getText().trim();
            String city = fields[6].getText().trim();
            String district = fields[7].getText().trim();
            String postal = fields[8].getText().trim();
            String country = fields[9].getText().trim();

            if (countryCode.isEmpty() || phone.isEmpty()
                    || house.isEmpty() || area.isEmpty()
                    || city.isEmpty() || district.isEmpty()
                    || country.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please fill in all required fields."
                );

                return;
            }

            if (!phone.matches("[0-9]+")) {

                JOptionPane.showMessageDialog(
                        this,
                        "Phone number must contain digits only."
                );

                return;
            }

            String cleanCountryCode = countryCode.replace("+", "");

            if (cleanCountryCode.equals("880")) {

                if (!phone.matches("1[3-9][0-9]{8}")) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Invalid Bangladesh mobile number!\n"
                            + "With +880, enter 10 digits starting from 13 to 19."
                    );

                    return;
                }

            } else {

                if (!phone.matches("[0-9]{7,15}")) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Please enter a valid phone number."
                    );

                    return;
                }
            }

            if (height <= 0 || weight <= 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Height and Weight must be greater than zero."
                );

                return;
            }

            Connection con = null;
            PreparedStatement pst = null;

            try {

                con = DBConnection.getConnection();

                String sql = "UPDATE Donor SET Country_Code=?, Phone=?, "
                        + "Height=?, Weight=?, House_Road=?, Area=?, "
                        + "City=?, District=?, Postal_Code=?, Country=? "
                        + "WHERE Donor_ID=?";

                pst = con.prepareStatement(sql);

                pst.setString(1, countryCode);
                pst.setString(2, phone);
                pst.setDouble(3, height);
                pst.setDouble(4, weight);
                pst.setString(5, house);
                pst.setString(6, area);
                pst.setString(7, city);
                pst.setString(8, district);
                pst.setString(9, postal);
                pst.setString(10, country);
                pst.setInt(11, donorId);

                int result = pst.executeUpdate();

                if (result > 0) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Profile updated successfully!"
                    );

                    showProfilePage();
                }

            } finally {

                if (pst != null) {
                    pst.close();
                }

                if (con != null) {
                    con.close();
                }
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter valid numeric values for Height and Weight."
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to update profile: " + e.getMessage()
            );
        }
    }

    public void loadProfile(JLabel values[]) {

        Connection con = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {

            con = DBConnection.getConnection();

            String sql = "SELECT * FROM Donor WHERE Donor_ID=?";

            pst = con.prepareStatement(sql);
            pst.setInt(1, donorId);

            rs = pst.executeQuery();

            if (rs.next()) {

                values[0].setText(rs.getString("Donor_ID"));
                values[1].setText(rs.getString("Name"));
                values[2].setText(rs.getString("Username"));
                values[3].setText(rs.getString("Blood_Group"));
                values[4].setText(rs.getString("Age"));
                values[5].setText(rs.getString("Gender"));

                String code = rs.getString("Country_Code");
                String phone = rs.getString("Phone");

                if (code == null) {
                    code = "";
                }

                if (phone == null) {
                    phone = "";
                }

                values[6].setText(code + " " + phone);

                String house = rs.getString("House_Road");
                String area = rs.getString("Area");
                String city = rs.getString("City");
                String district = rs.getString("District");
                String postal = rs.getString("Postal_Code");
                String country = rs.getString("Country");

                String address = "";

                if (house != null && !house.isEmpty()) {
                    address += house + ", ";
                }

                if (area != null && !area.isEmpty()) {
                    address += area + ", ";
                }

                if (city != null && !city.isEmpty()) {
                    address += city + ", ";
                }

                if (district != null && !district.isEmpty()) {
                    address += district + ", ";
                }

                if (postal != null && !postal.isEmpty()) {
                    address += postal + ", ";
                }

                if (country != null && !country.isEmpty()) {
                    address += country;
                }

                values[7].setText(address);

                values[8].setText(rs.getString("Height") + " ft");
                values[9].setText(rs.getString("Weight") + " kg");

                Date nextEligibleDate = rs.getDate("Next_Eligible_Date");

                if (nextEligibleDate == null) {
                    values[10].setText("N/A");
                } else {
                    values[10].setText(nextEligibleDate.toString());
                }

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Donor information not found."
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load profile information: " + e.getMessage()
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
}
