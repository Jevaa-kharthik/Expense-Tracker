package entity;

import java.time.LocalDate;

public class Income extends Transaction {

    public Income(String id, double amount, LocalDate date) {
        super(id, amount, date);
    }

    @Override
    public String getType() {
        return "Income";
    }

    public String toString() {
        return "%s | %.2f | %s".formatted(getType(), amount, date);
    }
    
}
