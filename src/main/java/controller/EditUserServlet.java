package controller;

import java.io.IOException;
import java.sql.ResultSet;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.UserDAO;

@WebServlet("/editUser")
public class EditUserServlet
extends HttpServlet {

protected void doGet(HttpServletRequest request,HttpServletResponse response)throws ServletException, IOException {

int id=Integer.parseInt(request.getParameter("id"));
ResultSet rs=UserDAO.getUserById(id);
request.setAttribute("rs",rs);
RequestDispatcher rd=request.getRequestDispatcher("/jsp/editUser.jsp");
rd.forward(request,response);
}
}
