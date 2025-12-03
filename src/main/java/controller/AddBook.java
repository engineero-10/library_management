package controller;

import DAO.AdminDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "add", urlPatterns = "/addBook")
public class AddBook extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String title = req.getParameter("title");
        String author = req.getParameter("author");
        String desc = req.getParameter("description");
        if (title.trim().isEmpty() || author.trim().isEmpty() || desc.trim().isEmpty()) {
            req.setAttribute("errorMessage", "Enter all the fields");
            req.getRequestDispatcher("addBook.jsp").forward(req, resp);
            return;
        }
        boolean result = AdminDao.addBook(title, author, desc);
        if (result) {
            resp.sendRedirect(req.getContextPath() + "/adminHome.jsp");
        }
    }
}
