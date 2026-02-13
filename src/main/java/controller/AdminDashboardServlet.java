package controller;

import java.io.IOException;
import java.sql.*;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.DBConnection;

@WebServlet("/adminDashboard")
public class AdminDashboardServlet extends HttpServlet {

protected void doGet(HttpServletRequest request,HttpServletResponse response)throws ServletException, IOException {

HttpSession session = request.getSession();
int adminId =(Integer)session.getAttribute("id");
try{
Connection con =DBConnection.getConnection();
String userQuery ="select * from crud_user where role='USER'";
PreparedStatement ps1 =con.prepareStatement(userQuery);
ResultSet users = ps1.executeQuery();
request.setAttribute("users", users);
String adminQuery ="select * from crud_user where id=?";
PreparedStatement ps2 =con.prepareStatement(adminQuery);

ps2.setInt(1, adminId);
ResultSet admin = ps2.executeQuery();
request.setAttribute("admin", admin);
RequestDispatcher rd =request.getRequestDispatcher("/jsp/adminDashboard.jsp");
rd.forward(request,response);

}catch(Exception e){
e.printStackTrace();
}

}
}
