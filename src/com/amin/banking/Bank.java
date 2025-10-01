package com.amin.banking;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Represents the bank itself, managing a collection of all accounts.
 */
public class Bank {
    // A HashMap is used for efficient lookup of accounts by their account number.
    private final Map<String, Account> accounts;

    public Bank() {
        this.accounts = new HashMap<>();
    }

    /**
     * Creates a new Account, assigns it a unique ID, and stores it.
     * @return The newly created Account object.
     */
    public Account createAccount() {
        // Generate a simple, random account number for this example.
        String accountNumber = UUID.randomUUID().toString().substring(0, 8);
        Account newAccount = new Account(accountNumber);
        accounts.put(accountNumber, newAccount);
        return newAccount;
    }

    /**
     * Retrieves an account by its account number.
     * @param accountNumber The unique identifier for the account.
     * @return The Account object if found, otherwise null.
     */
    public Account getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }
}