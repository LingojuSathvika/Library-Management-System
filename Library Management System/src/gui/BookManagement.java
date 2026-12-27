package gui;

import javax.swing.*;
import model.Book;
import dao.BookDAO;

public class BookManagement {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Book Management");

        // Book ID
        JLabel idLabel = new JLabel("Book ID:");
        idLabel.setBounds(50, 50, 100, 30);

        JTextField idField = new JTextField();
        idField.setBounds(150, 50, 200, 30);

        // Title
        JLabel titleLabel = new JLabel("Title:");
        titleLabel.setBounds(50, 100, 100, 30);

        JTextField titleField = new JTextField();
        titleField.setBounds(150, 100, 200, 30);

        // Author
        JLabel authorLabel = new JLabel("Author:");
        authorLabel.setBounds(50, 150, 100, 30);

        JTextField authorField = new JTextField();
        authorField.setBounds(150, 150, 200, 30);

        // Category
        JLabel categoryLabel = new JLabel("Category:");
        categoryLabel.setBounds(50, 200, 100, 30);

        JTextField categoryField = new JTextField();
        categoryField.setBounds(150, 200, 200, 30);

        // Add Book button
        JButton addButton = new JButton("Add Book");
        addButton.setBounds(150, 260, 120, 35);

        // View Books button
        JButton viewButton = new JButton("View Books");
        viewButton.setBounds(150, 310, 120, 35);


        // ---------------- VIEW BOOKS ----------------

        viewButton.addActionListener(e -> {

            BookDAO dao = new BookDAO();

            String books = dao.getAllBooks();

            if (books.isEmpty()) {

                JOptionPane.showMessageDialog(
                        frame,
                        "No books found!"
                );

            } else {

                JOptionPane.showMessageDialog(
                        frame,
                        books,
                        "All Books",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        });



        // ---------------- ADD BOOK ----------------

        addButton.addActionListener(e -> {

            try {

                int id = Integer.parseInt(idField.getText());

                String title = titleField.getText();
                String author = authorField.getText();
                String category = categoryField.getText();

                Book book = new Book(
                        id,
                        title,
                        author,
                        category
                );

                BookDAO dao = new BookDAO();

                if (dao.addBook(book)) {

                    JOptionPane.showMessageDialog(
                            frame,
                            "Book added successfully!"
                    );

                    // Clear fields
                    idField.setText("");
                    titleField.setText("");
                    authorField.setText("");
                    categoryField.setText("");

                } else {

                    JOptionPane.showMessageDialog(
                            frame,
                            "Failed to add book!"
                    );
                }

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        frame,
                        "Book ID must be a number!"
                );
            }
        });


        // ---------------- ADD COMPONENTS ----------------

        frame.add(idLabel);
        frame.add(idField);

        frame.add(titleLabel);
        frame.add(titleField);

        frame.add(authorLabel);
        frame.add(authorField);

        frame.add(categoryLabel);
        frame.add(categoryField);

        frame.add(addButton);
        frame.add(viewButton);


        // ---------------- FRAME SETTINGS ----------------

        frame.setSize(450, 400);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }
}