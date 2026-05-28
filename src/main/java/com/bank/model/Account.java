package com.bank.model;

import com.bank.exception.InsufficientBalanceException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Abstract base class for all account types.
 * Demonstrates ABSTRACTION and ENCAPSULATION (OOP concepts).
 */
public abstract class Account {

    private final String accountNumber;
    private final String holderName;
    private double balance;
    private final List<Transaction> transactions;

    public Account(String accountNumber, String holderName, double openingBalance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = openingBalance;
        this.transactions = new ArrayList<>();
        if (openingBalance > 0) {
            transactions.add(new Transaction("OPENING BALANCE", openingBalance, balance, LocalDateTime.now()));
        }
    }

    // Abstract methods - each account type implements these differently (POLYMORPHISM)
    public abstract String getAccountType();
    public abstract double getMinimumBalance();

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive.");
        }
        balance += amount;
        transactions.add(new Transaction("DEPOSIT", amount, balance, LocalDateTime.now()));
    }

    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }
        if (balance - amount < getMinimumBalance()) {
            throw new InsufficientBalanceException(
                    "Insufficient balance. Minimum balance of " + getMinimumBalance() + " must be maintained."
            );
        }
        balance -= amount;
        transactions.add(new Transaction("WITHDRAW", amount, balance, LocalDateTime.now()));
    }

    public void transferTo(Account target, double amount) throws InsufficientBalanceException {
        this.withdraw(amount);
        target.deposit(amount);
        // Tag the last two transactions as transfer-related
        this.transactions.set(this.transactions.size() - 1,
                new Transaction("TRANSFER TO " + target.accountNumber, amount, this.balance, LocalDateTime.now()));
        target.transactions.set(target.transactions.size() - 1,
                new Transaction("TRANSFER FROM " + this.accountNumber, amount, target.balance, LocalDateTime.now()));
    }

    // Getters (encapsulation)
    public String getAccountNumber() { return accountNumber; }
    public String getHolderName() { return holderName; }
    public double getBalance() { return balance; }
    public List<Transaction> getTransactions() { return new ArrayList<>(transactions); }

    @Override
    public String toString() {
        return accountNumber + " - " + holderName + " (" + getAccountType() + ")";
    }
}
