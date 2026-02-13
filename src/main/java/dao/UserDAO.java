package dao;

import java.sql.*;

public class UserDAO {

    public static ResultSet getUserById(int id) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "select * from crud_user where id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);
            return ps.executeQuery();
        } catch (Exception e) {
            return null;
        }
    }

    public static ResultSet getAllUsers() {
        try {
            Connection con = DBConnection.getConnection();
            String query = "select * from crud_user";
            PreparedStatement ps = con.prepareStatement(query);
            return ps.executeQuery();
        } catch (Exception e) {
            return null;
        }
    }

    public static boolean updateUser(int id,String username,String name,String email,String address,String role) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "update crud_user set username=?,name=?,email=?,address=?,role=? where id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, username);
            ps.setString(2, name);
            ps.setString(3, email);
            ps.setString(4, address);
            ps.setString(5, role);
            ps.setInt(6, id);
            int i = ps.executeUpdate();
            return i > 0;
        } catch (Exception e) {
            return false;
        }
    }
}
