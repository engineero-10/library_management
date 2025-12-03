package filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Admin;
import model.Student;

import java.io.IOException;

@WebFilter("/login.jsp")
public class LoginFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        resp.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        resp.setHeader("Pragma", "no-cache");
        resp.setHeader("Expires", "0");
        HttpSession session = req.getSession();
        Student student = (Student) session.getAttribute("student");
        Admin admin = (Admin) session.getAttribute("admin");
        if (student != null || admin != null) {
            session.removeAttribute("student");
            session.removeAttribute("admin");
            resp.sendRedirect("login.jsp");
        } else
            chain.doFilter(request, response);
    }
}
