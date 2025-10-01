# Console-Based Bank Account Management System

This is a simple but robust console-based banking application built with core Java. It simulates a real-world banking system, allowing users to create accounts, deposit funds, withdraw money, and view transaction histories.

## Features
- **Account Creation**: Generate a unique account number for new users.
- **Transactions**: Perform deposits and withdrawals with validation.
- **Balance Inquiry**: Check the current balance of any account.
- **Transaction History**: View a complete, timestamped history of all transactions for an account.

## Technologies Used
- **Core Java**: The entire application is built using standard Java libraries.
- **Object-Oriented Programming (OOP)**: The project is structured with distinct classes for `Account`, `Transaction`, and `Bank` to ensure a clean, modular, and scalable architecture.
- **Java Data Structures**: Utilizes `HashMap` for efficient account management and `ArrayList` for storing transaction histories.

## How to Run
1. Clone this repository.
2. Compile all the `.java` files from the root of the `src` directory:
   ```bash
   javac com/amin/banking/*.java