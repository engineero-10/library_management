package DAO;

import model.Student;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDao {
    public static Student checkStudent(String username, String password) throws SQLException {
        String sql = "select * from students where username=? and password=?";
        Student student = null;
        Connection connection = DBConnection.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement("select * from students where username=? and password=?");
        preparedStatement.setString(1, username);
        preparedStatement.setString(2, password);
        ResultSet resultSet = preparedStatement.executeQuery();
        if (resultSet.next()) {
            student = new Student(resultSet.getInt("student_id"), resultSet.getString("name"), resultSet.getString("email"), resultSet.getString("username"));
            resultSet.close();
            return student;
        }
        connection.close();
        return student;
    }

    public static boolean addStudent(String name, String email, String username, String password) {
        Connection connection = DBConnection.getConnection();
        try {
            PreparedStatement preparedStatement = connection.prepareStatement("INSERT INTO students (name, email, username, password) VALUES (?, ?, ?, ?)");
            preparedStatement.setString(1, name);
            preparedStatement.setString(2, email);
            preparedStatement.setString(3, username);
            preparedStatement.setString(4, password);
            if (preparedStatement.executeUpdate() > 0) {
                connection.close();
                return true;
            } else {
                return false;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
