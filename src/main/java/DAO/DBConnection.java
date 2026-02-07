package DAO;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class DBConnection {
	public static Connection getConnection() {
		 String driver="oracle.jdbc.driver.OracleDriver";
			String url="jdbc:oracle:thin:@//localhost:1521/XE";
			String password="tiger";
			String userName="system";

		 try {
			 Class.forName(driver);
				Connection con=DriverManager.getConnection(url,userName,password);
				return con;
			 
		 }catch(Exception e) {
			 System.out.println("not connected to db");
			 return null;
		 }
	 }	
}
