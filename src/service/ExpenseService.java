package service;

import database.DatabaseConnection;
import model.Expense;
import java.sql.*;
import java.time.LocalDate;

public class ExpenseService {

    public ExpenseService() {
        createTableIfNotExists();
    }

    // Create table if it doesn't exist
    private void createTableIfNotExists() {
        String sql = """
            CREATE TABLE IF NOT EXISTS expenses (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                category TEXT NOT NULL,
                amount REAL NOT NULL,
                date TEXT NOT NULL,
                description TEXT
            );
        """;
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Error creating table: " + e.getMessage());
        }
    }

    // Add expense
    public void addExpense(Expense expense) {
        String sql = "INSERT INTO expenses (category, amount, date, description) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, expense.getCategory());
            pstmt.setDouble(2, expense.getAmount());
            pstmt.setString(3, expense.getDate().toString());
            pstmt.setString(4, expense.getDescription());
            pstmt.executeUpdate();
            System.out.println("Expense added successfully!");
        } catch (SQLException e) {
            System.out.println("Error adding expense: " + e.getMessage());
        }
    }

    // View all expenses
    public void viewAllExpenses() {
        String sql = "SELECT * FROM expenses";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                System.out.printf("%d | %s | %.2f | %s | %s%n",
                        rs.getInt("id"),
                        rs.getString("category"),
                        rs.getDouble("amount"),
                        rs.getString("date"),
                        rs.getString("description"));
            }
        } catch (SQLException e) {
            System.out.println("Error viewing expenses: " + e.getMessage());
        }
    }

    // Delete expense by ID
    public void deleteExpense(int id) {
        String sql = "DELETE FROM expenses WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            System.out.println(rows > 0 ? "Expense deleted." : "Expense not found.");
        } catch (SQLException e) {
            System.out.println("Error deleting expense: " + e.getMessage());
        }
    }

    // Monthly report
    public void monthlyReport(int month, int year) {
        String sql = "SELECT SUM(amount) AS total FROM expenses WHERE strftime('%m', date)=? AND strftime('%Y', date)=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, String.format("%02d", month));
            pstmt.setString(2, String.valueOf(year));
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                System.out.println("Total for " + month + "/" + year + ": ₹" + rs.getDouble("total"));
            }
        } catch (SQLException e) {
            System.out.println("Error generating report: " + e.getMessage());
        }
    }

    // Category-wise report
    public void categoryWiseReport() {
        String sql = "SELECT category, SUM(amount) AS total FROM expenses GROUP BY category";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                System.out.printf("%s: ₹%.2f%n", rs.getString("category"), rs.getDouble("total"));
            }
        } catch (SQLException e) {
            System.out.println("Error generating category report: " + e.getMessage());
        }
    }
}
