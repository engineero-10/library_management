package controller;

import DAO.BookDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Student;

import java.io.IOException;

@WebServlet(name = "borrow", urlPatterns = "/borrowBook")
public class BorrowBook extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int bookId = Integer.parseInt(req.getParameter("bookId"));
        HttpSession session = req.getSession();
        Student student = (Student) session.getAttribute("student");
        int studentId = student.getId();
        boolean borrowed = BookDao.borrowBook(bookId, studentId);
        if (borrowed) {
            req.getRequestDispatcher("home.jsp").forward(req, resp);
        }
    }
}
