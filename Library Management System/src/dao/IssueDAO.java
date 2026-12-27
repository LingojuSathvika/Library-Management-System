package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import util.DBConnection;

public class IssueDAO {

    public boolean issueBook(int bookId, int memberId) {

        String checkSQL = "SELECT available FROM books WHERE book_id = ?";

        String issueSQL = "INSERT INTO issues "
                       + "(book_id, member_id, issue_date, status) "
                       + "VALUES (?, ?, CURDATE(), ?)";

        String updateSQL = "UPDATE books SET available = false "
                         + "WHERE book_id = ?";

        try {

            Connection con = DBConnection.getConnection();

            // Check book availability
            PreparedStatement check = con.prepareStatement(checkSQL);
            check.setInt(1, bookId);

            ResultSet rs = check.executeQuery();

            if (!rs.next()) {
                rs.close();
                check.close();
                con.close();
                return false;
            }

            boolean available = rs.getBoolean("available");

            rs.close();
            check.close();

            // If book is already issued
            if (!available) {
                con.close();
                return false;
            }

            // Insert issue details
            PreparedStatement ps = con.prepareStatement(issueSQL);

            ps.setInt(1, bookId);
            ps.setInt(2, memberId);
            ps.setString(3, "Issued");

            ps.executeUpdate();
            ps.close();

            // Make book unavailable
            PreparedStatement ps2 = con.prepareStatement(updateSQL);

            ps2.setInt(1, bookId);
            ps2.executeUpdate();
            ps2.close();

            con.close();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }
    public String getIssuedBooks() {

    String sql = "SELECT book_id, member_id, issue_date, status FROM issues WHERE status = 'Issued'";

    StringBuilder result = new StringBuilder();

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            result.append("Book ID: ")
                  .append(rs.getInt("book_id"))
                  .append("    Student ID: ")
                  .append(rs.getInt("member_id"))
                  .append("    Date: ")
                  .append(rs.getDate("issue_date"))
                  .append("    Status: ")
                  .append(rs.getString("status"))
                  .append("\n");
        }

        rs.close();
        ps.close();
        con.close();

    } catch (Exception e) {

        e.printStackTrace();
    }

    return result.toString();
}
}