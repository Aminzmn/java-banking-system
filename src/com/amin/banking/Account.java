package com.amin.banking;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a single bank account, holding its balance and a history of transactions.
 */
public class Account {
    private final String accountNumber;
    private double balance;
    private final List<Transaction> transactionHistory;

    public Account(String accountNumber) {
        this.accountNumber = accountNumber;
        this.balance = 0.0;
        this.transactionHistory = new ArrayList<>();
    }

    // Standard getter methods
    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    // Returns a copy of the transaction history to prevent external modification.
    public List<Transaction> getTransactionHistory() {
        return new ArrayList<>(transactionHistory);
    }

    /**
     * Adds a specified amount to the account balance and records the transaction.
     * @param amount The amount to deposit (must be positive).
     */
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactionHistory.add(new Transaction("DEPOSIT", amount));
        }
    }

    /**
     * Subtracts a specified amount from the account balance and records the transaction.
     * @param amount The amount to withdraw (must be positive and not exceed balance).
     * @return true if the withdrawal was successful, false otherwise.
     */
    public boolean withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            transactionHistory.add(new Transaction("WITHDRAWAL", amount));
            return true;
        }
        return false;
    }
}