package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class Register {
  public static boolean getRegister(int id,String name,String email,String password,String address) {
	try {
		Connection con=DBConnection.getConnection();
		String query="insert into  crud_user(id,name,email,password,address)values(?,?,?,?,?)";
		PreparedStatement ps=con.prepareStatement(query);
		ps.setInt(1, id);
		ps.setString(2, name);
		ps.setString(3, email);
		ps.setString(4, password);
		ps.setString(5, address);
		int i=ps.executeUpdate();
		 if(i > 0){
	            return true;
	        }else {
	        	return false;
	        }
	
       }catch(Exception e) {
    	   e.printStackTrace();
	   return false;
       }
   }
}

