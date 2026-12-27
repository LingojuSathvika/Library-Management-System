package gui;

import javax.swing.*;

public class Login {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Library Management System - Login");

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(100, 100, 100, 30);

        JTextField userField = new JTextField();
        userField.setBounds(200, 100, 200, 30);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(100, 150, 100, 30);

        JPasswordField passField = new JPasswordField();
        passField.setBounds(200, 150, 200, 30);

        JButton loginButton = new JButton("Login");
        loginButton.setBounds(200, 210, 100, 35);
        loginButton.addActionListener(e -> {
    String username = userField.getText();
    String password = new String(passField.getPassword());

    if (username.equals("admin") && password.equals("admin123")) {
    JOptionPane.showMessageDialog(frame, "Login Successful!");

    frame.dispose();

    Dashboard.main(null);
    }
    else {
        JOptionPane.showMessageDialog(frame, "Invalid Username or Password");
    }
});

        frame.add(userLabel);
        frame.add(userField);
        frame.add(passLabel);
        frame.add(passField);
        frame.add(loginButton);

        frame.setSize(500, 350);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}