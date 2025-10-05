package service;

import data.DataStore;
import entity.Transaction;
import java.util.Comparator;

public class ReportService {

    public void showAllTransactions() {
        System.out.println("\n--- All Transactions ---");
        DataStore.getTransactions().stream()
            .sorted(Comparator.comparing(Transaction::getDate))
            .forEach(System.out::println);
    }

    public void showSummary() {
        double totalIncome = DataStore.getTransactions().stream()
                .filter(t -> t.getType().equals("Income"))
                .mapToDouble(Transaction::getAmount)
                .sum();

        double totalExpense = DataStore.getTransactions().stream()
                .filter(t -> t.getType().equals("Expense"))
                .mapToDouble(Transaction::getAmount)
                .sum();

        System.out.println("\n--- Summary ---");
        System.out.printf("Total Income: ₹%.2f\n", totalIncome);
        System.out.printf("Total Expense: ₹%.2f\n", totalExpense);
        System.out.printf("Net Savings: ₹%.2f\n", totalIncome - totalExpense);
    }
}