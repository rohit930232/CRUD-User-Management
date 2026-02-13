package controller;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.Register;
import exception.UserAlreadyExistsException;

@WebServlet("/Register")
public class RegisterServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendRedirect(request.getContextPath()  + "/jsp/register.jsp" );
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String username = request.getParameter("username");
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String address = request.getParameter("address");
        String role = request.getParameter("role");

        try {
            boolean status =Register.getRegister(username,name,email, password,address, role);
            if (status) {
                response.sendRedirect( request.getContextPath() + "/jsp/login.jsp" );
            }
        } catch (UserAlreadyExistsException e) {
            request.setAttribute( "error", e.getMessage());
            RequestDispatcher rd =request.getRequestDispatcher("jsp/register.jsp" );
            rd.forward(request, response);
        }
    }
}
