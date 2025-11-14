import model.Expense;
import service.ExpenseService;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ExpenseService service = new ExpenseService();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== PERSONAL EXPENSE TRACKER ===");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Delete Expense");
            System.out.println("4. Monthly Report");
            System.out.println("5. Category-wise Report");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Category: ");
                    String category = sc.nextLine();
                    System.out.print("Amount: ");
                    double amount = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Date (YYYY-MM-DD): ");
                    LocalDate date = LocalDate.parse(sc.nextLine());
                    System.out.print("Description: ");
                    String desc = sc.nextLine();
                    service.addExpense(new Expense(category, amount, date, desc));
                }
                case 2 -> service.viewAllExpenses();
                case 3 -> {
                    System.out.print("Enter Expense ID to delete: ");
                    int id = sc.nextInt();
                    service.deleteExpense(id);
                }
                case 4 -> {
                    System.out.print("Enter month (1-12): ");
                    int month = sc.nextInt();
                    System.out.print("Enter year (e.g. 2025): ");
                    int year = sc.nextInt();
                    service.monthlyReport(month, year);
                }
                case 5 -> service.categoryWiseReport();
                case 0 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }
}
