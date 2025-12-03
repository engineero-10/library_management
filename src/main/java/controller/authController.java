package controller;

import DAO.AdminDao;
import DAO.UserDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Admin;
import model.BorrowedBook;
import model.Student;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet(name = "authcheck", value = "/authChecker")
public class authController extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action.equals("login")) {
            doLogin(req, resp);
        } else if (action.equals("register")) {
            doRegister(req, resp);
        } else {
            req.getRequestDispatcher("login.jsp").forward(req, resp);
        }
    }

    void doLogin(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String type = req.getParameter("type");
        if (username.trim().isEmpty() || password.trim().isEmpty()) {
            req.setAttribute("errorMessage", "Please , Enter username and password");
            req.getRequestDispatcher("login.jsp").forward(req, resp);
            return;
        }
        try {
            if (type.equals("student")) {

                Student student = UserDao.checkStudent(username, password);
                if (student != null) {
                    req.getSession().setAttribute("student", student);
                    resp.sendRedirect("home.jsp");

                } else {
                    req.setAttribute("errorMessage", "Invalid username or password");
                    req.getRequestDispatcher("login.jsp").forward(req, resp);

                }
            } else if (type.equals("admin")) {
                Admin admin = AdminDao.checkAdmin(username, password);
                if (admin != null) {
                    req.getSession().setAttribute("admin", admin);
                    List<BorrowedBook> borrowedBooks = AdminDao.borrowedBooks();
                    req.setAttribute("borrowedBooks", borrowedBooks);
                    resp.sendRedirect("adminHome.jsp");

                } else {
                    req.setAttribute("errorMessage", "Invalid username or password");
                    req.getRequestDispatcher("login.jsp").forward(req, resp);

                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    void doRegister(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        if (username.trim().isEmpty() || password.trim().isEmpty() || email.trim().isEmpty() || name.trim().isEmpty()) {
            req.setAttribute("errorMessage", "Please , Enter your data again.");
            req.getRequestDispatcher("login.jsp").forward(req, resp);
            return;
        }
        boolean isAdded = UserDao.addStudent(name, email, username, password);
        if (isAdded) {
            req.getRequestDispatcher("home.jsp").forward(req, resp);
        } else {
            req.getRequestDispatcher("login.jsp").forward(req, resp);
            req.setAttribute("errorMessage", "try again with another username or password");
        }
    }
}
