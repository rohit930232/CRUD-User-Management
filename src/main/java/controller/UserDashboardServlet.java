package controller;

import java.io.IOException;
import java.sql.ResultSet;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.UserDAO;

@WebServlet("/userDashboard")
public class UserDashboardServlet extends HttpServlet {

protected void doGet(HttpServletRequest request,HttpServletResponse response)throws ServletException, IOException {
HttpSession session =request.getSession(false);
int id =(Integer)session.getAttribute("id");

try{
ResultSet rs =UserDAO.getUserById(id);
request.setAttribute("user", rs);
RequestDispatcher rd =request.getRequestDispatcher("/jsp/userDashboard.jsp");
rd.forward(request, response);

}catch(Exception e){
e.printStackTrace();
}
}
}
