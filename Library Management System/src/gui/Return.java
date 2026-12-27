package gui;

import javax.swing.*;
import dao.ReturnDAO;

public class Return {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Return Book");

        // Book ID
        JLabel bookIdLabel = new JLabel("Book ID:");
        bookIdLabel.setBounds(50, 50, 100, 30);

        JTextField bookIdField = new JTextField();
        bookIdField.setBounds(150, 50, 200, 30);

        // Member ID
        JLabel memberIdLabel = new JLabel("Member ID:");
        memberIdLabel.setBounds(50, 100, 100, 30);

        JTextField memberIdField = new JTextField();
        memberIdField.setBounds(150, 100, 200, 30);

        // Return button
        JButton returnButton = new JButton("Return Book");
        returnButton.setBounds(150, 160, 120, 35);

        // View button
        JButton viewButton = new JButton("View");
        viewButton.setBounds(290, 160, 80, 35);

        viewButton.addActionListener(e -> {

    ReturnDAO dao = new ReturnDAO();

    String result = dao.getIssuedBooks();

    if (result.isEmpty()) {

        JOptionPane.showMessageDialog(
                frame,
                "No issued books found!"
        );

    } else {

        JOptionPane.showMessageDialog(
                frame,
                result,
                "Issued Books",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
});

        returnButton.addActionListener(e -> {

            if (bookIdField.getText().isEmpty()
                    || memberIdField.getText().isEmpty()) {

                JOptionPane.showMessageDialog(
                        frame,
                        "Please enter Book ID and Member ID!"
                );

            } else {

                try {

                    int bookId = Integer.parseInt(bookIdField.getText());
                    int memberId = Integer.parseInt(memberIdField.getText());

                    ReturnDAO dao = new ReturnDAO();

                    if (dao.returnBook(bookId, memberId)) {

                        JOptionPane.showMessageDialog(
                                frame,
                                "Book returned successfully!"
                        );

                        bookIdField.setText("");
                        memberIdField.setText("");

                    } else {

                        JOptionPane.showMessageDialog(
                                frame,
                                "No issued book found!"
                        );
                    }

                } catch (NumberFormatException ex) {

                    JOptionPane.showMessageDialog(
                            frame,
                            "Book ID and Member ID must be numbers!"
                    );
                }
            }
        });

        // Add components
        frame.add(bookIdLabel);
        frame.add(bookIdField);

        frame.add(memberIdLabel);
        frame.add(memberIdField);

        frame.add(returnButton);
        frame.add(viewButton);

        // Frame settings
        frame.setSize(450, 280);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }
}