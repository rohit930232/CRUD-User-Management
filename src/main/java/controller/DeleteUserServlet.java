package controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.DBConnection;

@WebServlet("/deleteUser")
public class DeleteUserServlet extends HttpServlet {

protected void doGet(HttpServletRequest request,HttpServletResponse response)throws ServletException, IOException {
int id =Integer.parseInt(request.getParameter("id"));
HttpSession session =request.getSession(false);
int loggedInId =(Integer)session.getAttribute("id");

try{
Connection con =DBConnection.getConnection();
String query ="delete from crud_user where id=?";
PreparedStatement ps =con.prepareStatement(query);
ps.setInt(1,id);
ps.executeUpdate();

if(id == loggedInId){
session.invalidate();
response.sendRedirect(request.getContextPath()+ "/jsp/register.jsp");
}
else{
response.sendRedirect(request.getContextPath()+ "/adminDashboard");
}
}catch(Exception e){
e.printStackTrace();
}
}
}
