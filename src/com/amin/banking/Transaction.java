package com.amin.banking;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Represents a single financial transaction (e.g., a deposit or withdrawal).
 * This is an immutable object, meaning its state cannot be changed after creation.
 */
public class Transaction {
    // The type of transaction, e.g., "DEPOSIT" or "WITHDRAWAL".
    private final String type;
    // The amount of money involved in the transaction.
    private final double amount;
    // The exact date and time the transaction was created.
    private final LocalDateTime timestamp;

    public Transaction(String type, double amount) {
        this.type = type;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
    }

    /**
     * Overrides the default toString method to provide a clean, human-readable
     * representation of the transaction.
     * @return A formatted string with transaction details.
     */
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return String.format("Timestamp: %s, Type: %s, Amount: $%.2f",
                timestamp.format(formatter), type, amount);
    }
}