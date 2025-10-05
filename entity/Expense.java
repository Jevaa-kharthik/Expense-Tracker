package entity;

import java.time.LocalDate;

public class Expense extends Transaction {

    public Expense(String id, double amount, String purpose, LocalDate date) {
        super(id, amount, purpose, date);
    }

    @Override
    public String getType() {
        return "Expense";
    }
    
}
