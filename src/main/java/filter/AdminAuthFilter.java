package filter;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebFilter("/adminDashboard")
public class AdminAuthFilter extends HttpFilter implements Filter {

    public void doFilter(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain chain)
            throws IOException, ServletException {

        HttpSession session =request.getSession(false);
        if (session == null) {response.sendRedirect( request.getContextPath()+ "/jsp/login.jsp");
            return;
        }

        String role =(String) session.getAttribute("role");
        if (role == null || !role.equals("ADMIN")) {
            response.sendRedirect(request.getContextPath() + "/jsp/login.jsp" );
            return;
        }

        chain.doFilter(request, response);
    }
}
