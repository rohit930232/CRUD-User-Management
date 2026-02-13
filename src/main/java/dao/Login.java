package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Login {

    public static ResultSet getLogin(String username) {

        try {
            Connection con =DBConnection.getConnection();
            String query = "select * from crud_user where username=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, username);
            return ps.executeQuery();

        } catch (Exception e) {
            return null;
        }
    }
}
