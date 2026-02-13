package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import exception.UserDeleteException;

public class DeleteUserDAO {

    public static boolean deleteUser(int id)
            throws UserDeleteException {

        try {
            Connection con =DBConnection.getConnection();
            String query ="delete from crud_user where id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);
            int i = ps.executeUpdate();
            if(i > 0) {
                return true;
            } else {
                throw new UserDeleteException("Unable to delete account");
            }

        } catch(Exception e) {
            throw new UserDeleteException( "Error while deleting account" );
        }
    }
}
