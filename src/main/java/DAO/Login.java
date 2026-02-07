package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Login {
	public static ResultSet getLogin(int id,String password) {
		try {
			Connection con=DBConnection.getConnection();
			String query="select id,name,email,address from  crud_user where id=? and password=?";
			PreparedStatement ps=con.prepareStatement(query);
			ps.setInt(1, id);
			ps.setString(2, password);
		ResultSet rs=ps.executeQuery();
		return rs;
	}catch(Exception e) {
		System.out.println("error come in login class");
		return null;
	}
	}

}
