
package com.mycompany.bloodbankdbms;

import java.awt.*;
import javax.swing.*;

public class LoginSelection extends JFrame {

    public LoginSelection() {

        setTitle("BLOOD BANK MANAGEMENT SYSTEM");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        getContentPane().setBackground(Color.WHITE);

        JLabel header = new JLabel("BLOOD BANK MANAGEMENT SYSTEM", JLabel.CENTER);
        header.setBounds(0, 0, 900, 70);
        header.setOpaque(true);
        header.setBackground(new Color(128, 0, 0));
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Arial", Font.BOLD, 20));
        add(header);

        JLabel title = new JLabel("LOGIN AS", JLabel.CENTER);
        title.setBounds(250, 100, 400, 50);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(new Color(128, 0, 0));
        add(title);

        JButton adminButton = new JButton("ADMIN LOGIN");
        adminButton.setBounds(325, 175, 250, 45);
        styleButton(adminButton);
        add(adminButton);

        JButton userButton = new JButton("USER LOGIN");
        userButton.setBounds(325, 240, 250, 45);
        styleButton(userButton);
        add(userButton);

        JButton donorButton = new JButton("DONOR LOGIN");
        donorButton.setBounds(325, 305, 250, 45);
        styleButton(donorButton);
        add(donorButton);

        JButton registrationButton = new JButton("USER REGISTRATION");
        registrationButton.setBounds(325, 370, 250, 45);
        styleButton(registrationButton);
        add(registrationButton);

        adminButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                new AdminLogin();
            }
        });

        userButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                new UserLogin();
            }
        });

        donorButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                new DonorLogin();
            }
        });

        registrationButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                new UserRegistration();
            }
        });

        setVisible(true);
    }

    public void styleButton(JButton button) {
        button.setBackground(new Color(180, 0, 0));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setFocusPainted(false);
    }
}
