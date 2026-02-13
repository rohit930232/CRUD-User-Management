package controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.DBConnection;

@WebServlet("/updateUser")
public class UpdateUserServlet extends HttpServlet {

protected void doPost(HttpServletRequest request,
HttpServletResponse response)
throws ServletException, IOException {

    int id = Integer.parseInt(request.getParameter("id"));
    String username = request.getParameter("username");
    String name = request.getParameter("name");
    String email = request.getParameter("email");
    String address = request.getParameter("address");
    String role = request.getParameter("role"); 

    try {

        Connection con = DBConnection.getConnection();
        String query ="update crud_user set username=?,name=?,email=?,address=?,role=? where id=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, username);
        ps.setString(2, name);
        ps.setString(3, email);
        ps.setString(4, address);
        ps.setString(5, role);
        ps.setInt(6, id);
        int i = ps.executeUpdate();
        if (i > 0) {
            HttpSession session = request.getSession();
            String loggedRole =
            (String) session.getAttribute("role");

            if ("ADMIN".equals(loggedRole)) {
                response.sendRedirect( request.getContextPath()+ "/adminDashboard");
            } else {
                response.sendRedirect(request.getContextPath() + "/userDashboard");
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}
}
