package entity;

import java.time.LocalDate;

public abstract class Transaction {
    protected String id;
    protected double amount;
    protected String purpose;
    protected LocalDate date;

    public Transaction(String id, double amount, LocalDate date) {
        this.id = id;
        this.amount = amount;
        this.date = date;
    }

    public Transaction(String id, double amount, String purpose, LocalDate date) {
        this.id = id;
        this.amount = amount;
        this.purpose = purpose;
        this.date = date;
    }

    public double getAmount() { return amount; }
    public LocalDate getDate() { return date; }
    public String getPurpose() { return purpose; }
    public abstract String getType();

    @Override
    public String toString() {
        return "%s | %.2f | %s | %s".formatted(getType(), amount, purpose, date);
    }

    public String toStringWithoutPurpose() {
        return "%s | %.2f | %s".formatted(getType(), amount, date);
    }
    
}
