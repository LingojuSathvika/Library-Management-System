package gui;

import javax.swing.*;

public class Dashboard {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Library Management System - Dashboard");

        JLabel title = new JLabel("LIBRARY MANAGEMENT SYSTEM");
        title.setBounds(230, 30, 300, 30);

        JButton bookButton = new JButton("Book Management");
        bookButton.setBounds(100, 100, 200, 50);
        bookButton.addActionListener(e -> {
        BookManagement.main(null);
        });

        JButton memberButton = new JButton("Member Management");
        memberButton.setBounds(350, 100, 200, 50);
        memberButton.addActionListener(e -> {
        MemberManagement.main(null);
        });

        JButton issueButton = new JButton("Issue Book");
        issueButton.setBounds(100, 180, 200, 50);
        issueButton.addActionListener(e -> {
        Issue.main(null);
        });

        JButton returnButton = new JButton("Return Book");
        returnButton.setBounds(350, 180, 200, 50);
        returnButton.addActionListener(e -> {
        Return.main(null);
        });

        JButton logoutButton = new JButton("Logout");
        logoutButton.setBounds(250, 270, 120, 40);
        logoutButton.addActionListener(e -> {
        frame.dispose();
        Login.main(null);
        });

        frame.add(title);
        frame.add(bookButton);
        frame.add(memberButton);
        frame.add(issueButton);
        frame.add(returnButton);
        frame.add(logoutButton);

        frame.setSize(650, 400);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}