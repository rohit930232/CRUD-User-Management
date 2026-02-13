package filter;

import java.io.IOException;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.*;

@WebFilter("/userDashboard")
public class UserAuthFilter extends HttpFilter {

    protected void doFilter(HttpServletRequest request,HttpServletResponse response,FilterChain chain)throws IOException, ServletException {

        HttpSession session =request.getSession(false);

        if(session == null) {
            response.sendRedirect(request.getContextPath()+ "/jsp/login.jsp");
            return;
        }

        Object userId = session.getAttribute("id");
        if(userId == null) {
           response.sendRedirect(request.getContextPath()+ "/jsp/login.jsp");
            return;
        }

        chain.doFilter(request, response);
    }
}
