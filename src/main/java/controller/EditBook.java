package controller;

import DAO.AdminDao;
import DAO.BookDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Book;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet(name = "edit", urlPatterns = "/editBook")
public class EditBook extends HttpServlet {
    int bookId;

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        bookId = Integer.parseInt(req.getParameter("bookId"));

        Book book = null;
        try {
            book = BookDao.getBookById(bookId);
            req.setAttribute("editBook", book);
            req.getRequestDispatcher("editBook.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String title = req.getParameter("title");
        String author = req.getParameter("author");
        String desc = req.getParameter("description");
        if (title.trim().isEmpty() || author.trim().isEmpty() || desc.trim().isEmpty()) {
            req.setAttribute("errorMessage", "Enter all the fields");
            req.getRequestDispatcher("addBook.jsp").forward(req, resp);
            return;
        }
        boolean result = AdminDao.updateBook(bookId, title, author, desc);
        if (result) {
            resp.sendRedirect(req.getContextPath() + "/adminHome.jsp");
        }
    }
}
