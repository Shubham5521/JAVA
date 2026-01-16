package com.ID_GENERATOR.ui;

import com.ID_GENERATOR.dao.StudentDAO;
import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class RegisterUI extends JFrame {

    private JTextField nameField, fatherField, dobField, programField, phoneField;

    public RegisterUI() {

        setTitle("XYZ College - Student Registration");
        setSize(450, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel heading = new JLabel("Student Registration Form");
        heading.setFont(new Font("Arial", Font.BOLD, 20));
        heading.setBounds(70, 20, 350, 30);
        add(heading);

        add(new JLabel("Student Name:")).setBounds(50, 80, 120, 25);
        nameField = new JTextField(); nameField.setBounds(200, 80, 180, 25); add(nameField);

        add(new JLabel("Father's Name:")).setBounds(50, 120, 120, 25);
        fatherField = new JTextField(); fatherField.setBounds(200, 120, 180, 25); add(fatherField);

        add(new JLabel("Date of Birth:")).setBounds(50, 160, 120, 25);
        dobField = new JTextField("DD-MM-YYYY"); dobField.setBounds(200, 160, 180, 25); add(dobField);

        add(new JLabel("Program:")).setBounds(50, 200, 120, 25);
        programField = new JTextField(); programField.setBounds(200, 200, 180, 25); add(programField);

        add(new JLabel("Phone No:")).setBounds(50, 240, 120, 25);
        phoneField = new JTextField(); phoneField.setBounds(200, 240, 180, 25); add(phoneField);

        JButton generateBtn = new JButton("Generate ID Card");
        generateBtn.setBounds(140, 310, 170, 40);
        add(generateBtn);
        generateBtn.addActionListener(e -> generateIDCard());

        setVisible(true);
    }

    private int generateID() {
        return 1000 + new Random().nextInt(9000);
    }

    private void generateIDCard() {

        String name = nameField.getText();
        String father = fatherField.getText();
        String dob = dobField.getText();
        String program = programField.getText();
        String phone = phoneField.getText();

        if(name.isEmpty() || father.isEmpty() || dob.isEmpty() || program.isEmpty() || phone.isEmpty()){
            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }

        int id = generateID();

        StudentDAO.saveStudent(id, name, father, dob, program, phone);

        new ID_CARD(id, name, father, dob, program, phone).setVisible(true);
    }
}
