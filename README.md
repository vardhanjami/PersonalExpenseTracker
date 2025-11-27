Project: Personal Expense Tracker — Java CLI + SQLite

Requirements: Java 8+, sqlite-jdbc (included)

Run: javac -cp ".:sqlite-jdbc-3.50.3.0.jar" src/**/*.java then java -cp ".:sqlite-jdbc-3.50.3.0.jar" Main (adjust classpath on Windows).

Features: Add/view/delete expenses, monthly totals, category-wise summary.

DB: expenses.db created automatically in project directory.

TODO: Input validation, edit expense, export CSV, unit tests with in-memory SQLite.
