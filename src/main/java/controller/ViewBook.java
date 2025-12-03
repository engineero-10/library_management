package controller;

import DAO.BookDao;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Book;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet(name = "viewBook", urlPatterns = "/viewBook")
public class ViewBook extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("bookId"));
        Book viewBook = null;
        try {
            viewBook = BookDao.getBookById(id);
            if (viewBook != null) {
                req.setAttribute("viewBook", viewBook);
                RequestDispatcher rd = req.getRequestDispatcher("/viewBook.jsp");
                rd.forward(req, resp);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
