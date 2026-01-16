package com.ID_GENERATOR.ui;

import javax.swing.*;
import java.awt.*;

public class ID_CARD extends JFrame {

    public ID_CARD(int id, String name, String fatherName, String dob, String program, String phone) {

        setTitle("XYZ College - Student ID Card");
        setSize(480, 320);
        setLocationRelativeTo(null);
        setLayout(null);

        JPanel card = new JPanel();
        card.setLayout(null);
        card.setBounds(30, 30, 400, 230);
        card.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2));
        add(card);

        JLabel college = new JLabel("XYZ COLLEGE");
        college.setFont(new Font("Arial", Font.BOLD, 18));
        college.setBounds(140, 10, 200, 30);
        card.add(college);

        card.add(new JLabel("ID: " + id)).setBounds(20, 50, 150, 20);
        card.add(new JLabel("Name: " + name)).setBounds(20, 80, 300, 20);
        card.add(new JLabel("Father: " + fatherName)).setBounds(20, 110, 300, 20);
        card.add(new JLabel("DOB: " + dob)).setBounds(20, 140, 200, 20);
        card.add(new JLabel("Program: " + program)).setBounds(20, 170, 300, 20);
        card.add(new JLabel("Phone: " + phone)).setBounds(20, 200, 300, 20);

        // Load Image
        ImageIcon icon = new ImageIcon(getClass().getResource("/images/User.png"));
        Image img = icon.getImage().getScaledInstance(90, 90, Image.SCALE_SMOOTH);
        JLabel imageLabel = new JLabel(new ImageIcon(img));
        imageLabel.setBounds(290, 70, 90, 90);
        card.add(imageLabel);

        // ❌ Do NOT call setVisible(true) here
    }
}

