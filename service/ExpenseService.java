package service;

import data.DataStore;
import entity.*;
import exception.InvalidAmountException;
import java.time.LocalDate;
import java.util.UUID;

public class ExpenseService {

    public void addExpense(double amount, String purpose) throws InvalidAmountException {
        if (amount <= 0) throw new InvalidAmountException("Amount must be greater than zero");
        Expense expense = new Expense(UUID.randomUUID().toString(), amount, purpose, LocalDate.now());
        DataStore.addTransaction(expense);
    }

    public void addIncome(double amount) throws InvalidAmountException {
        if (amount <= 0) throw new InvalidAmountException("Amount must be greater than zero");
        Income income = new Income(UUID.randomUUID().toString(), amount, LocalDate.now());
        DataStore.addTransaction(income);
    }


}