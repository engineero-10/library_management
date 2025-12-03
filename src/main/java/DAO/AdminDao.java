package DAO;

import model.Admin;
import model.Book;
import model.BorrowedBook;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AdminDao {
    public static Admin checkAdmin(String username, String password) {
        Admin admin = null;
        Connection conn = DBConnection.getConnection();
        String sql = "select * from admin where username=? and password=?";
        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String email = rs.getString("email");
                admin = new Admin(id, name, email, username);
            }
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return admin;
    }

    public static boolean addBook(String title, String author, String desc) {
        Connection conn = DBConnection.getConnection();
        String sql = "insert into books(title,author,description) values(?,?,?)";
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, title);
            stmt.setString(2, author);
            stmt.setString(3, desc);
            int result = stmt.executeUpdate();
            if (result > 0) {
                return true;
            }
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return false;
    }

    public static boolean updateBook(int id, String title, String author, String desc) {
        Connection conn = DBConnection.getConnection();
        String sql = "update books set title=?,author=?,description=? where book_id=?";
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, title);
            stmt.setString(2, author);
            stmt.setString(3, desc);
            stmt.setInt(4, id);
            int result = stmt.executeUpdate();
            if (result > 0) {
                return true;
            }
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return false;
    }

    public static boolean deleteBook(int id) {
        Connection conn = DBConnection.getConnection();
        String sql = "delete from books where book_id=?";
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            int result = stmt.executeUpdate();
            if (result > 0) {
                return true;
            }
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return false;
    }

    public static List<Book> getAllBooks() {
        return BookDao.getAllBooks();
    }

    public static List<BorrowedBook> borrowedBooks() {
        List<BorrowedBook> borrowedBooks = new ArrayList<>();
        Connection con = DBConnection.getConnection();
        String sql = """
                        SELECT * FROM borrowedbooks;
                """;
        try {
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                int bookId = rs.getInt("book_id");
                int studentId = rs.getInt("student_id");
                String name = rs.getString("name");
                String title = rs.getString("title");
                String email = rs.getString("email");
                String date = rs.getString("borrow_date");
                borrowedBooks.add(new BorrowedBook(studentId, name, email, bookId, title, date));
            }
            con.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return borrowedBooks;
    }
}
