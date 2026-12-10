
package com.mycompany.bloodbankdbms;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JComboBox;
import javax.swing.JScrollPane;
import javax.swing.JOptionPane;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AddDonor extends JFrame {

    JPanel headerPanel, menuPanel, formPanel, contentPanel;

    JLabel headerLabel, titleLabel;

    JTextField nameField, usernameField, ageField;
    JTextField phoneField, heightField, weightField;
    JTextField houseRoadField, areaField, cityField;
    JTextField districtField, postalCodeField, countryField;

    JPasswordField passwordField;

    JComboBox<String> genderBox, bloodBox, countryCodeBox;

    JButton saveButton, clearButton, backButton;
    JButton homeButton, addButton, searchButton;
    JButton viewButton, availableBloodButton;
    JButton eligibilityButton, aboutButton, exitButton;

    Cursor cursor;

    AddDonor() {

        setLayout(null);

        headerPanel = new JPanel();
        headerPanel.setBounds(0, 0, 900, 40);
        headerPanel.setBackground(new Color(128, 0, 0));
        headerPanel.setLayout(null);

        headerLabel = new JLabel("BLOOD BANK MANAGEMENT SYSTEM");
        headerLabel.setForeground(Color.WHITE);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 16));
        headerLabel.setBounds(20, 8, 350, 25);

        headerPanel.add(headerLabel);
        add(headerPanel);

        menuPanel = new JPanel();
        menuPanel.setBounds(0, 40, 170, 520);
        menuPanel.setBackground(new Color(120, 0, 0));
        menuPanel.setLayout(null);

        cursor = new Cursor(Cursor.HAND_CURSOR);

        homeButton = addMenuButton("Home", 8);
        addButton = addMenuButton("Add Donor", 63);
        searchButton = addMenuButton("Search Donor", 118);
        viewButton = addMenuButton("View Donors", 173);
        availableBloodButton = addMenuButton("Available Blood", 228);
        eligibilityButton = addMenuButton("Eligibility Check", 283);
        aboutButton = addMenuButton("About", 338);
        exitButton = addMenuButton("Exit", 393);

        menuPanel.add(homeButton);
        menuPanel.add(addButton);
        menuPanel.add(searchButton);
        menuPanel.add(viewButton);
        menuPanel.add(availableBloodButton);
        menuPanel.add(eligibilityButton);
        menuPanel.add(aboutButton);
        menuPanel.add(exitButton);

        add(menuPanel);

        formPanel = new JPanel();
        formPanel.setBounds(170, 40, 730, 520);
        formPanel.setLayout(null);
        formPanel.setBackground(Color.WHITE);

        contentPanel = new JPanel();
        contentPanel.setLayout(null);
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setPreferredSize(new java.awt.Dimension(710, 540));

        titleLabel = new JLabel("ADD NEW DONOR");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        titleLabel.setForeground(new Color(150, 0, 0));
        titleLabel.setBounds(40, 15, 300, 30);
        contentPanel.add(titleLabel);

        addLabel("Username", 40, 65);
        usernameField = addTextField(150, 65, 190);

        addLabel("Password", 380, 65);
        passwordField = new JPasswordField();
        passwordField.setBounds(490, 65, 190, 30);
        contentPanel.add(passwordField);

        addLabel("Name", 40, 110);
        nameField = addTextField(150, 110, 190);

        addLabel("Age", 380, 110);
        ageField = addTextField(490, 110, 190);

        addLabel("Gender", 40, 155);
        String[] genders = {
            "Select Gender", "Male", "Female", "Other"
        };

        genderBox = new JComboBox<>(genders);
        genderBox.setBounds(150, 155, 190, 30);
        contentPanel.add(genderBox);

        addLabel("Blood Group", 380, 155);
        String[] bloodGroups = {
            "Select Blood Group", "A+", "A-", "B+", "B-",
            "AB+", "AB-", "O+", "O-"
        };

        bloodBox = new JComboBox<>(bloodGroups);
        bloodBox.setBounds(490, 155, 190, 30);
        contentPanel.add(bloodBox);

        addLabel("Country Code", 40, 200);

        String[] codes = {
            "+880", "+91", "+61", "+1", "+44"
        };

        countryCodeBox = new JComboBox<>(codes);
        countryCodeBox.setBounds(150, 200, 80, 30);
        contentPanel.add(countryCodeBox);

        addLabel("Phone", 250, 200);
        phoneField = addTextField(300, 200, 150);

        addLabel("Height (ft)", 40, 245);
        heightField = addTextField(150, 245, 190);

        addLabel("Weight (kg)", 380, 245);
        weightField = addTextField(490, 245, 190);

        addLabel("House/Road", 40, 290);
        houseRoadField = addTextField(150, 290, 190);

        addLabel("Area", 380, 290);
        areaField = addTextField(490, 290, 190);

        addLabel("City", 40, 335);
        cityField = addTextField(150, 335, 190);

        addLabel("District", 380, 335);
        districtField = addTextField(490, 335, 190);

        addLabel("Postal Code", 40, 380);
        postalCodeField = addTextField(150, 380, 190);

        addLabel("Country", 380, 380);
        countryField = addTextField(490, 380, 190);

        saveButton = new JButton("SAVE");
        clearButton = new JButton("CLEAR");
        backButton = new JButton("BACK");

        saveButton.setBounds(180, 455, 100, 40);
        clearButton.setBounds(300, 455, 100, 40);
        backButton.setBounds(420, 455, 100, 40);

        saveButton.setBackground(new Color(128, 0, 0));
        saveButton.setForeground(Color.WHITE);

        clearButton.setBackground(new Color(128, 0, 0));
        clearButton.setForeground(Color.WHITE);

        backButton.setBackground(new Color(128, 0, 0));
        backButton.setForeground(Color.WHITE);

        saveButton.setCursor(cursor);
        clearButton.setCursor(cursor);
        backButton.setCursor(cursor);

        contentPanel.add(saveButton);
        contentPanel.add(clearButton);
        contentPanel.add(backButton);

        JScrollPane scroll = new JScrollPane(contentPanel);
        scroll.setBounds(0, 0, 730, 520);
        scroll.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        formPanel.add(scroll);
        add(formPanel);

        saveButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                saveDonor();
            }
        });

        clearButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                clearForm();
            }
        });

        backButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                openHome();
            }
        });

        homeButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                openHome();
            }
        });

        addButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                JOptionPane.showMessageDialog(
                        AddDonor.this,
                        "You are already on Add Donor page."
                );
            }
        });

        searchButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                SearchDonor search = new SearchDonor();
                openPage(search);
            }
        });

        viewButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                ViewDonor view = new ViewDonor();
                openPage(view);
            }
        });

        availableBloodButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                AvailableBlood blood = new AvailableBlood();
                openPage(blood);
            }
        });

        eligibilityButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                EligibilityCheck check = new EligibilityCheck();
                openPage(check);
            }
        });

        aboutButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                About about = new About();
                openPage(about);
            }
        });

        exitButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                System.exit(0);
            }
        });
    }

    public JButton addMenuButton(String text, int y) {

        JButton button = new JButton(text);

        button.setBounds(15, y, 140, 38);
        button.setBackground(new Color(180, 0, 0));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setCursor(cursor);

        return button;
    }

    public void addLabel(String text, int x, int y) {

        JLabel label = new JLabel(text);
        label.setBounds(x, y, 110, 25);
        contentPanel.add(label);
    }

    public JTextField addTextField(int x, int y, int width) {

        JTextField field = new JTextField();
        field.setBounds(x, y, width, 30);
        contentPanel.add(field);

        return field;
    }

    public void saveDonor() {

        String username = usernameField.getText().trim();
        String password = String.valueOf(passwordField.getPassword());
        String name = nameField.getText().trim();
        String age = ageField.getText().trim();
        String gender = genderBox.getSelectedItem().toString();
        String blood = bloodBox.getSelectedItem().toString();

        String countryCode = countryCodeBox.getSelectedItem().toString();
        String phone = phoneField.getText().trim();

        String height = heightField.getText().trim();
        String weight = weightField.getText().trim();

        String houseRoad = houseRoadField.getText().trim();
        String area = areaField.getText().trim();
        String city = cityField.getText().trim();
        String district = districtField.getText().trim();
        String postalCode = postalCodeField.getText().trim();
        String country = countryField.getText().trim();

        if (username.isEmpty() || password.isEmpty()
                || name.isEmpty() || age.isEmpty()
                || phone.isEmpty() || height.isEmpty()
                || weight.isEmpty() || houseRoad.isEmpty()
                || area.isEmpty() || city.isEmpty()
                || district.isEmpty() || postalCode.isEmpty()
                || country.isEmpty()
                || genderBox.getSelectedIndex() == 0
                || bloodBox.getSelectedIndex() == 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill all fields."
            );

            return;
        }

        if (!phone.matches("[0-9]{7,15}")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Enter a valid phone number using digits only."
            );

            return;
        }

        int donorAge;
        double donorHeight;
        double donorWeight;

        try {

            donorAge = Integer.parseInt(age);
            donorHeight = Double.parseDouble(height);
            donorWeight = Double.parseDouble(weight);

            if (donorAge <= 0 || donorHeight <= 0 || donorWeight <= 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Age, Height and Weight must be greater than zero."
                );

                return;
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Age must be an integer and Height/Weight must be numbers."
            );

            return;
        }

        String address = houseRoad + ", " + area + ", "
                + city + ", " + district + ", "
                + postalCode + ", " + country;

        String sql = "INSERT INTO Donor "
                + "(Name, Username, Password, Blood_Group, Age, Gender, "
                + "Phone, Address, Height, Weight, Country_Code, "
                + "House_Road, Area, City, District, Postal_Code, Country) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {

            Connection con = DBConnection.getConnection();

            if (con == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Database connection failed."
                );

                return;
            }

            try (PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setString(1, name);
                pst.setString(2, username);
                pst.setString(3, password);
                pst.setString(4, blood);
                pst.setInt(5, donorAge);
                pst.setString(6, gender);
                pst.setString(7, phone);
                pst.setString(8, address);
                pst.setDouble(9, donorHeight);
                pst.setDouble(10, donorWeight);
                pst.setString(11, countryCode);
                pst.setString(12, houseRoad);
                pst.setString(13, area);
                pst.setString(14, city);
                pst.setString(15, district);
                pst.setString(16, postalCode);
                pst.setString(17, country);

                pst.executeUpdate();

                JOptionPane.showMessageDialog(
                        this,
                        "Donor Registered Successfully!"
                );

                clearForm();
            }

            con.close();

        } catch (SQLException ex) {

            if (ex.getErrorCode() == 1062) {

                JOptionPane.showMessageDialog(
                        this,
                        "Username or phone number already exists."
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Database Error: " + ex.getMessage()
                );
            }
        }
    }

    public void clearForm() {

        usernameField.setText("");
        passwordField.setText("");
        nameField.setText("");
        ageField.setText("");
        phoneField.setText("");
        heightField.setText("");
        weightField.setText("");

        houseRoadField.setText("");
        areaField.setText("");
        cityField.setText("");
        districtField.setText("");
        postalCodeField.setText("");
        countryField.setText("");

        genderBox.setSelectedIndex(0);
        bloodBox.setSelectedIndex(0);
        countryCodeBox.setSelectedIndex(0);
    }

    public void openHome() {

        Home home = new Home();

        home.setTitle("BLOOD BANK MANAGEMENT SYSTEM");
        home.setSize(900, 600);
        home.setLocationRelativeTo(null);
        home.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        home.setVisible(true);

        dispose();
    }

    public void openPage(JFrame page) {

        page.setTitle("BLOOD BANK MANAGEMENT SYSTEM");
        page.setSize(900, 600);
        page.setLocationRelativeTo(null);
        page.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        page.setVisible(true);

        dispose();
    }
}
