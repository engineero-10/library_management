package controller;

import DAO.BookDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Book;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "showbooks", urlPatterns = "/showBooks")
public class ShowAllBooks extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Book> books = BookDao.getAllBooks();
        req.setAttribute("allBooks", books);
        req.getRequestDispatcher("allBooks.jsp").forward(req, resp);
    }
}
