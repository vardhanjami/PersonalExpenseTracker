package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    // URL points to local SQLite DB file
    private static final String URL = "jdbc:sqlite:expenses.db";

    // Method to get a connection to DB
    public static Connection getConnection() {
        try {
    Class.forName("org.sqlite.JDBC"); // Load SQLite JDBC driver
    return DriverManager.getConnection(URL);
} catch (ClassNotFoundException e) {
    System.out.println("SQLite JDBC driver not found: " + e.getMessage());
} catch (SQLException e) {
    System.out.println("Database connection failed: " + e.getMessage());
}
return null;

    }
}
