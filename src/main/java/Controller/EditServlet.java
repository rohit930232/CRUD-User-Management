package Controller;

import java.io.IOException;
import java.sql.ResultSet;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import DAO.EditData;
import DAO.Update;

/**
 * Servlet implementation class EditServlet
 */
@WebServlet("/EditServlet")
public class EditServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public EditServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 int id = Integer.parseInt(request.getParameter("id"));
			    try {
			        ResultSet rs =EditData.getEditUser(id);
			        if(rs != null && rs.next()){        
			            HttpSession session =request.getSession();
			            session.setAttribute("id", rs.getInt("id"));
			            session.setAttribute("name",rs.getString("name"));
			            session.setAttribute("email",rs.getString("email"));
			            session.setAttribute("address",rs.getString("address"));
			            
			        }
			        RequestDispatcher rd =request.getRequestDispatcher("jsp/edit.jsp");
		        rd.forward(request, response);
			    } catch(Exception e){
			        e.printStackTrace();
			    }
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int id = Integer.parseInt(request.getParameter("id"));
	        String name =request.getParameter("name");
	        String email = request.getParameter("email");
	        String address = request.getParameter("address");
	        
            boolean status =Update.updateUser(id, name, email,address);
	        if(status){
	        	response.sendRedirect(request.getContextPath() + "/jsp/dashboard.jsp");
	        }
	        else{
	            response.sendRedirect("jsp/edit.jsp");
	        }
	}

}
