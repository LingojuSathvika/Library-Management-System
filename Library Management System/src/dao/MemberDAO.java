package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import util.DBConnection;
import model.Member;

public class MemberDAO {

    public boolean addMember(Member member) {

        String sql = "INSERT INTO members "
                   + "(member_id, name, email, phone) "
                   + "VALUES (?, ?, ?, ?)";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, member.getMemberId());
            ps.setString(2, member.getName());
            ps.setString(3, member.getEmail());
            ps.setString(4, member.getPhone());

            ps.executeUpdate();

            ps.close();
            con.close();

            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    public String getAllMembers() {

    StringBuilder result = new StringBuilder();

    String sql = "SELECT * FROM members";

    try {
        Connection con = DBConnection.getConnection();

        java.sql.Statement st = con.createStatement();
        java.sql.ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {

            result.append("Member ID: ")
                  .append(rs.getInt("member_id"))
                  .append("\n");

            result.append("Name: ")
                  .append(rs.getString("name"))
                  .append("\n");

            result.append("Email: ")
                  .append(rs.getString("email"))
                  .append("\n");

            result.append("Phone: ")
                  .append(rs.getString("phone"))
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