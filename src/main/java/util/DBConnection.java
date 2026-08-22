package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String url = String.format(
            "jdbc:mysql://%s:%s/%s?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC",
            environmentValue("DB_HOST", "localhost"),
            environmentValue("DB_PORT", "3306"),
            environmentValue("DB_NAME", "library_management"));
    private static final String user = environmentValue("DB_USER", "root");
    private static final String password = environmentValue("DB_PASSWORD", "1204");

    private static String environmentValue(String name, String defaultValue) {
        String value = System.getenv(name);
        return value == null || value.isBlank() ? defaultValue : value;
    }

    public static Connection getConnection() {
        Connection connection = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(url, user, password);
            return connection;
        } catch (SQLException | ClassNotFoundException e) {

            throw new RuntimeException(e);
        }
    }
}
