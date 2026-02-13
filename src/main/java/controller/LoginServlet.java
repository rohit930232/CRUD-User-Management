package controller;

import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.Login;
import exception.InvalidCredentialsException;
import util.PasswordUtil;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,HttpServletResponse response)throws ServletException, IOException {

        String username =request.getParameter("username");
        String password = request.getParameter("password");
        String roleInput =request.getParameter("role");
        try {
            ResultSet rs =Login.getLogin(username);
            if(rs != null && rs.next()) {
                String dbPassword =rs.getString("password");
                String dbRole =rs.getString("role");
                String hashedInput =PasswordUtil.hashPassword(password);

                if(!dbPassword.equals(hashedInput)|| !dbRole.equals(roleInput)) {
                    throw new InvalidCredentialsException("Invalid username, password or role"
                    );
                }

                HttpSession session =request.getSession();
                session.setAttribute("id", rs.getInt("id"));
                session.setAttribute("username", rs.getString("username"));
                session.setAttribute("role",dbRole);
                session.setMaxInactiveInterval( 60 * 60 * 24 * 15);

                Cookie cookie =new Cookie("loginUser",rs.getString("username"));
                cookie.setMaxAge(60 * 60 * 24 * 15);
                cookie.setPath("/");
                response.addCookie(cookie);
                if(dbRole.equals("ADMIN")) {
                    response.sendRedirect( request.getContextPath() + "/adminDashboard");
                } else {
                    response.sendRedirect(request.getContextPath() + "/userDashboard");
                }
            } else {
                throw new InvalidCredentialsException("Invalid username or password");
            }

        } catch(SQLException e) {
            throw new ServletException(e);
        } catch(InvalidCredentialsException e) {
            request.setAttribute("error",e.getMessage() );
            RequestDispatcher rd = request.getRequestDispatcher("jsp/login.jsp");
            rd.forward(request, response);
        }
    }
}
