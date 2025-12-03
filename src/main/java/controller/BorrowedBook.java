package controller;

import DAO.AdminDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;


@WebServlet(name = "borrowedBook", urlPatterns = "/borrowedBook")
public class BorrowedBook extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<model.BorrowedBook> borrowedBooks = AdminDao.borrowedBooks();
        req.setAttribute("borrowedBook", borrowedBooks);
        req.getRequestDispatcher("borrowedBook.jsp").forward(req, resp);
    }
}
