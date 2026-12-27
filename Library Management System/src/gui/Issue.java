package gui;

import javax.swing.*;
import dao.IssueDAO;

public class Issue {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Issue Book");

        JLabel bookIdLabel = new JLabel("Book ID:");
        bookIdLabel.setBounds(50, 50, 100, 30);

        JTextField bookIdField = new JTextField();
        bookIdField.setBounds(150, 50, 200, 30);

        JLabel studentIdLabel = new JLabel("Student ID:");
        studentIdLabel.setBounds(50, 100, 100, 30);

        JTextField studentIdField = new JTextField();
        studentIdField.setBounds(150, 100, 200, 30);

        JButton issueButton = new JButton("Issue Book");
        issueButton.setBounds(150, 160, 120, 35);

        JButton viewButton = new JButton("View Issued Books");
        viewButton.setBounds(130, 210, 170, 35);

        viewButton.addActionListener(e -> {
        IssueDAO dao = new IssueDAO();
        String issuedBooks = dao.getIssuedBooks();
        if (issuedBooks.isEmpty()) {

        JOptionPane.showMessageDialog(
                frame,
                "No issued books found!"
        );

    } else {

        JOptionPane.showMessageDialog(
                frame,
                issuedBooks,
                "Issued Books",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
});

        issueButton.addActionListener(e -> {

            if (bookIdField.getText().isEmpty()
                    || studentIdField.getText().isEmpty()) {

                JOptionPane.showMessageDialog(
                        frame,
                        "Please enter Book ID and Student ID!"
                );

            } else {

    try {

        int bookId = Integer.parseInt(bookIdField.getText());
        int memberId = Integer.parseInt(studentIdField.getText());

        IssueDAO dao = new IssueDAO();

        if (dao.issueBook(bookId, memberId)) {

            JOptionPane.showMessageDialog(
                    frame,
                    "Book issued successfully!"
            );

            bookIdField.setText("");
            studentIdField.setText("");

        } else {

            JOptionPane.showMessageDialog(
                    frame,
                    "Book is not available!"
            );
        }

    } catch (NumberFormatException ex) {

        JOptionPane.showMessageDialog(
                frame,
                "Book ID and Student ID must be numbers!"
        );
    }
    }
        });

        frame.add(bookIdLabel);
        frame.add(bookIdField);

        frame.add(studentIdLabel);
        frame.add(studentIdField);

        frame.add(issueButton);
        frame.add(viewButton);

        frame.setSize(450, 330);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }
}