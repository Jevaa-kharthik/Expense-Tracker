package data;

import entity.Transaction;
import java.util.ArrayList;
import java.util.List;

public class DataStore {
    private static final List<Transaction> transactions = new ArrayList<>();

    public static void addTransaction(Transaction t) {
        transactions.add(t);
    }

    public static List<Transaction> getTransactions() {
        return List.copyOf(transactions); // Immutable copy
    }
}