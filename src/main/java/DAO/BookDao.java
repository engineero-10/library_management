package DAO;

import model.Book;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BookDao {
    public static List<Book> getBorrowedBook(int studentId) {
        List<Book> borrowedBook = new ArrayList<>();
        Connection con = DBConnection.getConnection();
        String sql = """
                    SELECT 
                        b.book_id,
                        b.title,
                        b.author,
                        w.borrow_date,
                        w.book_description
                       FROM borrows w
                       JOIN books b ON b.book_id = w.book_id
                        WHERE w.student_id = ?
                """;
        try {
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, studentId);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                int bookId = rs.getInt("book_id");
                String title = rs.getString("title");
                String description = rs.getString("book_description");
                String author = rs.getString("author");
                String borrowDate = rs.getString("borrow_date");
                borrowedBook.add(new Book(bookId, title, description, author, borrowDate, false));
            }
            con.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return borrowedBook;
    }

    public static Book getBookById(int bookId) throws SQLException {
        Book book = null;
        Connection con = DBConnection.getConnection();
        String sql = """
                
                        SELECT * FROM books where book_id=?;
                """;
        try {
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, bookId);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                book = new Book(rs.getInt("book_id"), rs.getString("title"), rs.getString("author"), rs.getString("description"), rs.getBoolean("status"));
            }
            pst.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        con.close();
        return book;
    }

    public static boolean returnBook(int bookId) throws SQLException {
        Connection con = DBConnection.getConnection();
        String updateSql = "UPDATE books SET status=? WHERE book_id=?";
        String deleteSql = "DELETE FROM borrows WHERE book_id=?";

        try {
            con.setAutoCommit(false);

            PreparedStatement pst1 = con.prepareStatement(updateSql);
            pst1.setBoolean(1, true);
            pst1.setInt(2, bookId);
            int updateRows = pst1.executeUpdate();

            PreparedStatement pst2 = con.prepareStatement(deleteSql);
            pst2.setInt(1, bookId);
            int deleteRows = pst2.executeUpdate();

            if (updateRows > 0 && deleteRows > 0) {
                con.commit();
                return true;
            } else {
                con.rollback();
                return false;
            }

        } catch (Exception e) {
            con.rollback();
            throw e;
        } finally {
            con.setAutoCommit(true);
            con.close();
        }
    }

    public static List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();
        Connection con = DBConnection.getConnection();
        String sql = """
                        SELECT * FROM books;
                """;
        try {
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                int bookId = rs.getInt("book_id");
                String title = rs.getString("title");
                String author = rs.getString("author");
                boolean isAvailable = rs.getBoolean("status");
                String description = rs.getString("description");
                books.add(new Book(bookId, title, author, description, isAvailable));
            }
            con.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return books;
    }

    public static boolean borrowBook(int bookId, int studentId) {
        Connection con = DBConnection.getConnection();
        String insertSql = """
                insert into borrows (book_id,student_id) values (?,?)
                """;
        try {
            PreparedStatement pst = con.prepareStatement(insertSql);
            pst.setInt(1, bookId);
            pst.setInt(2, studentId);
            int insertRows = pst.executeUpdate();
            if (insertRows > 0) {
                return true;
            }
            con.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return false;
    }
}
