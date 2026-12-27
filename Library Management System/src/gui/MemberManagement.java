package gui;

import javax.swing.*;
import model.Member;
import dao.MemberDAO;

public class MemberManagement {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Member Management");

        JLabel idLabel = new JLabel("Member ID:");
        idLabel.setBounds(50, 50, 100, 30);

        JTextField idField = new JTextField();
        idField.setBounds(150, 50, 200, 30);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50, 100, 100, 30);

        JTextField nameField = new JTextField();
        nameField.setBounds(150, 100, 200, 30);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(50, 150, 100, 30);

        JTextField emailField = new JTextField();
        emailField.setBounds(150, 150, 200, 30);

        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setBounds(50, 200, 100, 30);

        JTextField phoneField = new JTextField();
        phoneField.setBounds(150, 200, 200, 30);

        JButton addButton = new JButton("Add Member");
        addButton.setBounds(150, 260, 130, 35);

        addButton.addActionListener(e -> {

            try {
                int id = Integer.parseInt(idField.getText());
                String name = nameField.getText();
                String email = emailField.getText();
                String phone = phoneField.getText();

                Member member =
                        new Member(id, name, email, phone);

                MemberDAO dao = new MemberDAO();

                if (dao.addMember(member)) {

                    JOptionPane.showMessageDialog(
                            frame,
                            "Member added successfully!"
                    );

                    idField.setText("");
                    nameField.setText("");
                    emailField.setText("");
                    phoneField.setText("");

                } else {

                    JOptionPane.showMessageDialog(
                            frame,
                            "Failed to add member!"
                    );
                }

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        frame,
                        "Member ID must be a number!"
                );
            }
        });
        JButton viewButton = new JButton("View Members");
viewButton.setBounds(150, 310, 130, 35);

viewButton.addActionListener(e -> {

    MemberDAO dao = new MemberDAO();

    String members = dao.getAllMembers();

    if (members.isEmpty()) {
        JOptionPane.showMessageDialog(
                frame,
                "No members found!"
        );
    } else {
        JOptionPane.showMessageDialog(
                frame,
                members,
                "All Members",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
});

        frame.add(idLabel);
        frame.add(idField);
        frame.add(nameLabel);
        frame.add(nameField);
        frame.add(emailLabel);
        frame.add(emailField);
        frame.add(phoneLabel);
        frame.add(phoneField);
        frame.add(addButton);
        frame.add(viewButton);

        frame.setSize(450, 420);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }
}