
package com.mycompany.bloodbankdbms;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JComboBox;
import javax.swing.JScrollPane;
import javax.swing.BorderFactory;
import javax.swing.JOptionPane;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.BorderLayout;
import java.awt.Cursor;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DonorRegistration extends JFrame {

    JTextField nameField;
    JTextField usernameField;
    JPasswordField passwordField;
    JTextField ageField;

    JComboBox<String> genderBox;
    JComboBox<String> bloodGroupBox;
    JComboBox<String> countryCodeBox;
    JComboBox<String> countryBox;

    JTextField phoneField;
    JTextField houseRoadField;
    JTextField areaField;
    JTextField cityField;
    JTextField districtField;
    JTextField postalCodeField;
    JTextField heightField;
    JTextField weightField;

    Color headerColor = new Color(128, 0, 0);
    Color buttonColor = new Color(180, 0, 0);
    Color backgroundColor = new Color(248, 232, 232);
    Color cardColor = Color.WHITE;

    String[] countries = {
        "Bangladesh", "India", "Pakistan", "Nepal", "Bhutan",
        "Sri Lanka", "Maldives", "Afghanistan", "United States",
        "United Kingdom", "Canada", "Australia", "New Zealand",
        "Saudi Arabia", "United Arab Emirates", "Qatar", "Kuwait",
        "Oman", "Bahrain", "Malaysia", "Singapore", "Indonesia",
        "Thailand", "China", "Japan", "South Korea", "Turkey",
        "Germany", "France", "Italy", "Spain", "Netherlands",
        "Sweden", "Norway", "Denmark", "Finland", "Russia",
        "South Africa", "Brazil", "Mexico", "Egypt"
    };

    String[] countryCodes = {
        "+880", "+91", "+92", "+977", "+975",
        "+94", "+960", "+93", "+1",
        "+44", "+1", "+61", "+64",
        "+966", "+971", "+974", "+965",
        "+968", "+973", "+60", "+65", "+62",
        "+66", "+86", "+81", "+82", "+90",
        "+49", "+33", "+39", "+34", "+31",
        "+46", "+47", "+45", "+358", "+7",
        "+27", "+55", "+52", "+20"
    };

    public DonorRegistration() {

        setTitle("Donor Registration");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        getContentPane().setBackground(backgroundColor);

        JLabel header = new JLabel(
                "BLOOD BANK MANAGEMENT SYSTEM", JLabel.CENTER
        );
        header.setOpaque(true);
        header.setBackground(headerColor);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Arial", Font.BOLD, 22));
        header.setPreferredSize(new Dimension(900, 65));

        add(header, BorderLayout.NORTH);

        JLabel title = new JLabel("DONOR REGISTRATION", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(headerColor);

        JPanel formPanel = new JPanel(new GridLayout(0, 2, 15, 12));
        formPanel.setBackground(backgroundColor);

        nameField = new JTextField();
        usernameField = new JTextField();
        passwordField = new JPasswordField();
        ageField = new JTextField();

        genderBox = new JComboBox<String>(
                new String[]{"Select Gender", "Male", "Female", "Other"}
        );

        bloodGroupBox = new JComboBox<String>(
                new String[]{"Select Blood Group", "A+", "A-", "B+", "B-",
                    "AB+", "AB-", "O+", "O-"}
        );

        countryCodeBox = new JComboBox<String>(countryCodes);
        countryCodeBox.setSelectedItem("+880");

        phoneField = new JTextField();

        houseRoadField = new JTextField();
        areaField = new JTextField();
        cityField = new JTextField();
        districtField = new JTextField();
        postalCodeField = new JTextField();

        countryBox = new JComboBox<String>(countries);
        countryBox.setSelectedItem("Bangladesh");

        heightField = new JTextField();
        weightField = new JTextField();

        JPanel phonePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        phonePanel.setBackground(backgroundColor);

        countryCodeBox.setPreferredSize(new Dimension(100, 30));
        phoneField.setPreferredSize(new Dimension(220, 30));

        phonePanel.add(countryCodeBox);
        phonePanel.add(phoneField);

        addField(formPanel, "Full Name:", nameField);
        addField(formPanel, "Username:", usernameField);
        addField(formPanel, "Password:", passwordField);
        addField(formPanel, "Age:", ageField);
        addField(formPanel, "Gender:", genderBox);
        addField(formPanel, "Blood Group:", bloodGroupBox);
        addField(formPanel, "Phone:", phonePanel);
        addField(formPanel, "House / Road:", houseRoadField);
        addField(formPanel, "Area:", areaField);
        addField(formPanel, "City:", cityField);
        addField(formPanel, "District:", districtField);
        addField(formPanel, "Postal Code:", postalCodeField);
        addField(formPanel, "Country:", countryBox);
        addField(formPanel, "Height (feet):", heightField);
        addField(formPanel, "Weight (kg):", weightField);

        countryBox.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                int index = countryBox.getSelectedIndex();

                if (index >= 0 && index < countryCodes.length) {
                    countryCodeBox.setSelectedIndex(index);
                }
            }
        });

        countryCodeBox.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                int index = countryCodeBox.getSelectedIndex();

                if (index >= 0 && index < countries.length) {
                    countryBox.setSelectedIndex(index);
                }
            }
        });

        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBackground(backgroundColor);
        centerPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 25, 10, 25)
        );

        centerPanel.add(title, BorderLayout.NORTH);

        JScrollPane scrollPane = new JScrollPane(formPanel);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(backgroundColor);

        centerPanel.add(scrollPane, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(backgroundColor);

        JButton registerButton = new JButton("REGISTER");
        registerButton.setBackground(buttonColor);
        registerButton.setForeground(Color.WHITE);
        registerButton.setFont(new Font("Arial", Font.BOLD, 14));
        registerButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        registerButton.setFocusPainted(false);

        JButton clearButton = new JButton("CLEAR");
        clearButton.setBackground(buttonColor);
        clearButton.setForeground(Color.WHITE);
        clearButton.setFont(new Font("Arial", Font.BOLD, 14));
        clearButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        clearButton.setFocusPainted(false);

        JButton backButton = new JButton("BACK");
        backButton.setBackground(headerColor);
        backButton.setForeground(Color.WHITE);
        backButton.setFont(new Font("Arial", Font.BOLD, 14));
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backButton.setFocusPainted(false);

        buttonPanel.add(registerButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(backButton);

        add(buttonPanel, BorderLayout.SOUTH);

        registerButton.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                registerDonor();
            }
        });

        clearButton.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                clearFields();
            }
        });

        backButton.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                dispose();
                new DonorLogin();
            }
        });

        setVisible(true);
    }

    public void addField(JPanel panel, String labelText, Component field) {

        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setForeground(headerColor);

        panel.add(label);
        panel.add(field);
    }

    public void registerDonor() {

        String name = nameField.getText().trim();
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        String ageText = ageField.getText().trim();

        String gender = genderBox.getSelectedItem().toString();
        String bloodGroup = bloodGroupBox.getSelectedItem().toString();

        String countryCode = countryCodeBox.getSelectedItem().toString();
        String phone = phoneField.getText().trim();

        String houseRoad = houseRoadField.getText().trim();
        String area = areaField.getText().trim();
        String city = cityField.getText().trim();
        String district = districtField.getText().trim();
        String postalCode = postalCodeField.getText().trim();
        String country = countryBox.getSelectedItem().toString();

        String heightText = heightField.getText().trim();
        String weightText = weightField.getText().trim();

        if (name.isEmpty() || username.isEmpty() || password.isEmpty()
                || ageText.isEmpty() || phone.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Please fill in Name, Username, Password, Age and Phone.");
            return;
        }

        if (gender.equals("Select Gender")) {
            JOptionPane.showMessageDialog(this,
                    "Please select Gender.");
            return;
        }

        if (bloodGroup.equals("Select Blood Group")) {
            JOptionPane.showMessageDialog(this,
                    "Please select Blood Group.");
            return;
        }

        if (!countryCode.matches("\\+[0-9]{1,5}")) {
            JOptionPane.showMessageDialog(this,
                    "Invalid Country Code.");
            return;
        }

        // Phone Number Validation
        if (!phone.matches("[0-9]+")) {

            JOptionPane.showMessageDialog(this,
                    "Phone number must contain digits only.");
            return;
        }

        String cleanCountryCode = countryCode.replace("+", "");

        if (cleanCountryCode.equals("880")) {

            if (!phone.matches("1[3-9][0-9]{8}")) {

                JOptionPane.showMessageDialog(this,
                        "Invalid Bangladesh mobile number!\n"
                        + "With +880, enter 10 digits starting from 13 to 19.");

                return;
            }

        } else {

            if (!phone.matches("[0-9]{7,15}")) {

                JOptionPane.showMessageDialog(this,
                        "Phone number must contain 7 to 15 digits.");

                return;
            }
        }

        int age;

        try {

            age = Integer.parseInt(ageText);

            if (age < 1 || age > 120) {
                JOptionPane.showMessageDialog(this,
                        "Please enter a valid Age.");
                return;
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                    "Age must be a number.");
            return;
        }

        double height = 0;
        double weight = 0;

        try {

            if (!heightText.isEmpty()) {

                height = Double.parseDouble(heightText);

                if (height <= 0) {
                    JOptionPane.showMessageDialog(this,
                            "Height must be greater than 0.");
                    return;
                }
            }

            if (!weightText.isEmpty()) {

                weight = Double.parseDouble(weightText);

                if (weight <= 0) {
                    JOptionPane.showMessageDialog(this,
                            "Weight must be greater than 0.");
                    return;
                }
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                    "Height and Weight must be numeric.");
            return;
        }

        String address = houseRoad + ", " + area + ", " + city
                + ", " + district + ", " + postalCode + ", " + country;

        Connection con = null;
        PreparedStatement checkPst = null;
        ResultSet checkRs = null;
        PreparedStatement pst = null;

        try {

            con = DBConnection.getConnection();

            if (con == null) {
                JOptionPane.showMessageDialog(this,
                        "Database connection failed!");
                return;
            }

            String checkSql = "SELECT Donor_ID FROM Donor WHERE Username=?";

            checkPst = con.prepareStatement(checkSql);
            checkPst.setString(1, username);

            checkRs = checkPst.executeQuery();

            if (checkRs.next()) {
                JOptionPane.showMessageDialog(this,
                        "Username already exists!");
                return;
            }

            checkRs.close();
            checkPst.close();

            String sql = "INSERT INTO Donor "
                    + "(Name, Username, Password, Blood_Group, Age, Gender, "
                    + "Phone, Address, Height, Weight, Availability, Country_Code, "
                    + "House_Road, Area, City, District, Postal_Code, Country) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 1, ?, ?, ?, ?, ?, ?, ?)";

            pst = con.prepareStatement(sql);

            pst.setString(1, name);
            pst.setString(2, username);
            pst.setString(3, password);
            pst.setString(4, bloodGroup);
            pst.setInt(5, age);
            pst.setString(6, gender);
            pst.setString(7, phone);
            pst.setString(8, address);

            if (heightText.isEmpty()) {
                pst.setNull(9, java.sql.Types.DECIMAL);
            } else {
                pst.setDouble(9, height);
            }

            if (weightText.isEmpty()) {
                pst.setNull(10, java.sql.Types.DECIMAL);
            } else {
                pst.setDouble(10, weight);
            }

            pst.setString(11, countryCode);
            pst.setString(12, houseRoad);
            pst.setString(13, area);
            pst.setString(14, city);
            pst.setString(15, district);
            pst.setString(16, postalCode);
            pst.setString(17, country);

            int result = pst.executeUpdate();

            if (result > 0) {

                JOptionPane.showMessageDialog(this,
                        "Donor Registration Successful!");

                dispose();
                new DonorLogin();
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(this,
                    "Database Error: " + e.getMessage());

        } finally {

            try {
                if (checkRs != null) {
                    checkRs.close();
                }
                if (checkPst != null) {
                    checkPst.close();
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

    public void clearFields() {

        nameField.setText("");
        usernameField.setText("");
        passwordField.setText("");
        ageField.setText("");

        genderBox.setSelectedIndex(0);
        bloodGroupBox.setSelectedIndex(0);

        countryBox.setSelectedItem("Bangladesh");
        countryCodeBox.setSelectedItem("+880");
        phoneField.setText("");

        houseRoadField.setText("");
        areaField.setText("");
        cityField.setText("");
        districtField.setText("");
        postalCodeField.setText("");

        heightField.setText("");
        weightField.setText("");
    }
}
