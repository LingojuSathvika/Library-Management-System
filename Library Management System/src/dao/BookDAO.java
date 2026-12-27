package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import util.DBConnection;
import model.Book;

public class BookDAO {

    public boolean addBook(Book book) {

        String sql = "INSERT INTO books "
                   + "(book_id, title, author, category, available) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, book.getBookId());
            ps.setString(2, book.getTitle());
            ps.setString(3, book.getAuthor());
            ps.setString(4, book.getCategory());
            ps.setBoolean(5, book.isAvailable());

            ps.executeUpdate();

            ps.close();
            con.close();

            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    public String getAllBooks() {

    StringBuilder result = new StringBuilder();

    String sql = "SELECT * FROM books";

    try {
        Connection con = DBConnection.getConnection();

        java.sql.Statement st = con.createStatement();
        java.sql.ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            result.append("Book ID: ")
                  .append(rs.getInt("book_id"))
                  .append("\n");

            result.append("Title: ")
                  .append(rs.getString("title"))
                  .append("\n");

            result.append("Author: ")
                  .append(rs.getString("author"))
                  .append("\n");

            result.append("Category: ")
                  .append(rs.getString("category"))
                  .append("\n");

            result.append("Available: ")
                  .append(rs.getBoolean("available"))
                  .append("\n");

            result.append("--------------------------\n");
        }

        rs.close();
        st.close();
        con.close();

    } catch (Exception e) {
        e.printStackTrace();
    }

    return result.toString();
}
}