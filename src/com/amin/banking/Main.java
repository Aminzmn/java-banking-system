package com.amin.banking;

import java.util.Scanner;

/**
 * The main entry point for the application.
 * This class handles all user input and console output.
 */
public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        Scanner scanner = new Scanner(System.in);

        // Main application loop that displays the menu and processes user choices.
        while (true) {
            System.out.println("\n--- Banking System Menu ---");
            System.out.println("1. Create New Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. View Balance");
            System.out.println("5. View Transaction History");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume the leftover newline character.

            switch (choice) {
                case 1:
                    // Logic to create a new bank account.
                    Account newAccount = bank.createAccount();
                    System.out.println("Account created successfully!");
                    System.out.println("Your new account number is: " + newAccount.getAccountNumber());
                    break;
                case 2:
                    // Logic to handle deposits.
                    System.out.print("Enter account number: ");
                    String depositAccNum = scanner.nextLine();
                    Account depositAcc = bank.getAccount(depositAccNum);
                    if (depositAcc != null) {
                        System.out.print("Enter amount to deposit: ");
                        double depositAmount = scanner.nextDouble();
                        depositAcc.deposit(depositAmount);
                        System.out.println("Deposit successful.");
                    } else {
                        System.out.println("Account not found.");
                    }
                    break;
                case 3:
                    System.out.print("Enter account number: ");
                    String withdrawAccNum = scanner.nextLine();
                    Account withdrawAcc = bank.getAccount(withdrawAccNum);
                    if (withdrawAcc != null) {
                        System.out.print("Enter amount to withdraw: ");
                        double withdrawAmount = scanner.nextDouble();
                        if (withdrawAcc.withdraw(withdrawAmount)) {
                            System.out.println("Withdrawal successful.");
                        } else {
                            System.out.println("Withdrawal failed. Insufficient funds.");
                        }
                    } else {
                        System.out.println("Account not found.");
                    }
                    break;
                case 4:
                    System.out.print("Enter account number: ");
                    String balanceAccNum = scanner.nextLine();
                    Account balanceAcc = bank.getAccount(balanceAccNum);
                    if (balanceAcc != null) {
                        System.out.printf("Current balance: $%.2f%n", balanceAcc.getBalance());
                    } else {
                        System.out.println("Account not found.");
                    }
                    break;
                case 5:
                    System.out.print("Enter account number: ");
                    String historyAccNum = scanner.nextLine();
                    Account historyAcc = bank.getAccount(historyAccNum);
                    if (historyAcc != null) {
                        System.out.println("--- Transaction History for " + historyAccNum + " ---");
                        for (Transaction tx : historyAcc.getTransactionHistory()) {
                            System.out.println(tx);
                        }
                    } else {
                        System.out.println("Account not found.");
                    }
                    break;
                case 6:
                    // Exits the application.
                    System.out.println("Exiting. Thank you!");
                    scanner.close();
                    return; // End the main method.
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}