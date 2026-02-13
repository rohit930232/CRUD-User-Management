package controller;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.DeleteUserDAO;
import exception.UserDeleteException;

@WebServlet("/deleteOwnAccount")
public class DeleteOwnAccountServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,HttpServletResponse response)throws ServletException, IOException {
        int id =Integer.parseInt( request.getParameter("id") );
        try {
            boolean status =DeleteUserDAO.deleteUser(id);
            if(status) {
                HttpSession session =request.getSession(false);
                if(session != null) {
                    session.invalidate();
                }

                request.setAttribute( "msg","Your account deleted successfully");
                RequestDispatcher rd = request.getRequestDispatcher("jsp/register.jsp");
                rd.forward(request, response);
            }
        } catch(UserDeleteException e) {
            request.setAttribute( "error",e.getMessage());
            RequestDispatcher rd = request.getRequestDispatcher("jsp/userDashboard.jsp");
            rd.forward(request, response);
        }
    }
}
