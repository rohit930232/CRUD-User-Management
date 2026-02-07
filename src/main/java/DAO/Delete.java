package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class Delete {
	public static boolean deleteUser(int id){

	    boolean b= false;

	    try {
	    	Connection con=DBConnection.getConnection();
	        String query ="DELETE FROM  crud_user WHERE id=?";
	        PreparedStatement ps =con.prepareStatement(query);
	        ps.setInt(1, id);
	        int row = ps.executeUpdate();
	        if(row > 0){
	            b= true;
	        }
	    } catch(Exception e){
	      System.out.println("error comes in delete class");
	    }
	    return b;
	}

}
