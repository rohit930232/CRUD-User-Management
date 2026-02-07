package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class EditData {
	public static ResultSet getEditUser(int id){
	    try {
	    	Connection con=DBConnection.getConnection();
	        String query ="SELECT id,name,email,address FROM  crud_user WHERE id=?";
	        PreparedStatement ps =con.prepareStatement(query);
	        ps.setInt(1, id);
	        ResultSet rs = ps.executeQuery();
	       return rs;
	    } catch(Exception e){
	    	System.out.println("error comes in editData class");
	    	return null;
	    }

	    
	}

}
