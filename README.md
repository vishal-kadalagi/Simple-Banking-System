# Simple Banking System in Java

This is a comprehensive banking system implementation in Java that includes features for managing customer accounts, deposits, withdrawals, and balance checks with proper error handling.

## Features

- **Bank Account Management**: Create, manage, and track bank accounts
- **Customer Management**: Handle customer information and multiple accounts per customer
- **Transaction Operations**: Deposit, withdraw, and check balance functionality
- **Error Handling**: Comprehensive error handling for invalid operations
- **Indian Banking Standards**: Includes Indian-specific banking information and formats
- **Interactive Interface**: User-friendly command-line interface

## Classes

### BankAccount
- Represents a bank account with account number, holder name, balance, and type
- Supports deposit, withdrawal, and balance checking operations
- Includes proper validation and error handling

### Customer
- Represents a banking customer with personal information
- Manages multiple accounts per customer
- Provides methods to add/remove accounts and display customer information

### IndianBankingSystem
- Main system class with interactive menu
- Implements Indian banking standards and information
- Provides complete banking operations through a command-line interface

## How to Run

### Java Backend
1. Compile the Java files:
   ```bash
   javac BankAccount.java Customer.java IndianBankingSystem.java
   ```

2. Run the system:
   ```bash
   java IndianBankingSystem
   ```

### Web Frontend
1. Open `index.html` in a web browser to use the attractive graphical interface
2. The web interface allows you to:
   - Create and manage accounts
   - Perform deposits and withdrawals
   - Check balances
   - Manage customers
   - View transaction history

## Functionality

- Create new customers with personal information
- Create new accounts (Savings/Current) with initial deposits
- Deposit money to accounts with validation
- Withdraw money with sufficient balance checking
- Check account balances
- Display customer information and all accounts
- Indian banking standards and currency (Rs.) support

## Error Handling

- Prevents withdrawals that exceed account balance
- Validates deposit and withdrawal amounts
- Checks for valid account numbers
- Prevents duplicate account creation for customers
- Provides clear error messages for invalid operations

## Indian Banking Specifics

- Indian Rupee (Rs.) currency notation
- 12-digit account number format
- Indian banking hours and information
- Sample IFSC and MICR codes
- GST registration information