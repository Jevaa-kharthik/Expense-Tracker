package main;

import exception.InvalidAmountException;
import service.ExpenseService;
import service.ReportService;
import util.InputUtil;

public class ExpenseTrackerApp {
    public static void main(String[] args) {
        ExpenseService expenseService = new ExpenseService();
        ReportService reportService = new ReportService();

        while (true) {
            System.out.println("\n===== Expense Tracker =====");
            System.out.println("1. Add Income");
            System.out.println("2. Add Expense");
            System.out.println("3. Transactions");
            System.out.println("4. Summary");
            System.out.println("5. Exit");

            int choice = Integer.parseInt(InputUtil.nextLine("Choose an option: "));

            try {
                switch (choice) {
                    case 1 -> {
                        double amount = InputUtil.nextDouble("Enter income amount: ");
                        expenseService.addIncome(amount);
                    }
                    case 2 -> {
                        double amount = InputUtil.nextDouble("Enter expense amount: ");
                        String purpose = InputUtil.nextLine("Purpose of Expense: ");
                        expenseService.addExpense(amount, purpose);
                    }
                    case 3 -> reportService.showAllTransactions();
                    case 4 -> reportService.showSummary();
                    case 5 -> {
                        System.out.println("Exiting... Goodbye!");
                        return;
                    }
                    default -> System.out.println("Invalid choice!");
                }
            } catch (InvalidAmountException e) {
                System.err.println("Error: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.err.println("Please enter valid numbers.");
            }
        }
    }
}