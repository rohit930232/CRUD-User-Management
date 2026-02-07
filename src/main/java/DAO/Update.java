package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class Update {
	public static boolean updateUser(int id,String name,String email,String address){
	    boolean status = false;
	    try {
           Connection con=DBConnection.getConnection();
	        String query ="UPDATE  crud_user SET name=?, email=?, address=? WHERE id=?";
	        PreparedStatement ps =con.prepareStatement(query);
	        ps.setString(1, name);
	        ps.setString(2, email);
	        ps.setString(3, address);
	        
	        ps.setInt(4, id);
	        
	        int rows = ps.executeUpdate();
	        if(rows > 0){
	            status = true;
	        }
	    } catch(Exception e){
	       System.out.println("erorr comes in update class  ");
	    }

	    return status;
	}

}
