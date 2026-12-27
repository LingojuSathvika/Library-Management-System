package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import util.DBConnection;

public class ReturnDAO {

    public boolean returnBook(int bookId, int memberId) {

        String returnSQL = "UPDATE issues "
                         + "SET return_date = CURDATE(), status = 'Returned' "
                         + "WHERE book_id = ? AND member_id = ? AND status = 'Issued'";

        String updateSQL = "UPDATE books SET available = true "
                         + "WHERE book_id = ?";

        try {

            Connection con = DBConnection.getConnection();

            // Update issue details
            PreparedStatement ps = con.prepareStatement(returnSQL);

            ps.setInt(1, bookId);
            ps.setInt(2, memberId);

            int rows = ps.executeUpdate();

            ps.close();

            // Make the book available again
            if (rows > 0) {

                PreparedStatement ps2 = con.prepareStatement(updateSQL);

                ps2.setInt(1, bookId);

                ps2.executeUpdate();

                ps2.close();
            }

            con.close();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }
    public String getIssuedBooks() {

    String sql = "SELECT book_id, member_id, issue_date, status FROM issues WHERE status = 'Returned'";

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