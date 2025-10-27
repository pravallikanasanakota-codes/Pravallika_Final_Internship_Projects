package quizapp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;  // ✅ add this for SQLException

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/quizdb";
    private static final String USER = "root"; // your MySQL username
    private static final String PASS = "pravallika@123"; // your MySQL password

    private static Connection conn = null;

    public static Connection getConnection() {
        try {
            if (conn == null || conn.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                conn = DriverManager. getConnection(URL, USER, PASS);
               System.out.println("Database conneted succesfully");
            }
        } catch (ClassNotFoundException e) {
            System.out.println(" MySQL Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Database connection failed: " + e.getMessage());
        }
        return conn;
    }
}
