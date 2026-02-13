package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import exception.UserAlreadyExistsException;
import util.PasswordUtil;

public class Register {

    public static boolean getRegister(String username,String name, String email,String password,String address, String role)
            throws UserAlreadyExistsException {

        try {
            Connection con = DBConnection.getConnection();
            String checkQuery = "select username from crud_user where username=?";
            PreparedStatement checkPs =con.prepareStatement(checkQuery);
            checkPs.setString(1, username);
            ResultSet rs = checkPs.executeQuery();
            if (rs.next()) {
                throw new UserAlreadyExistsException("Username already exists. Try another.");
            }

            String hashedPassword =PasswordUtil.hashPassword(password);
            String query ="insert into crud_user" +"(id,username,name,email,password,address,role) " +"values(user_seq.nextval,?,?,?,?,?,?)";
            PreparedStatement ps =con.prepareStatement(query);
            ps.setString(1, username);
            ps.setString(2, name);
            ps.setString(3, email);
            ps.setString(4, hashedPassword);
            ps.setString(5, address);
            ps.setString(6, role);
            int i = ps.executeUpdate();
            return i > 0;

        } catch (UserAlreadyExistsException e) {
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
