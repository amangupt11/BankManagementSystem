package com.bank.model;

/**
 * Savings account - 4% interest, minimum balance 1000.
 * Demonstrates INHERITANCE.
 */
public class SavingsAccount extends Account {

    private static final double MIN_BALANCE = 1000.0;
    private static final double INTEREST_RATE = 0.04;

    public SavingsAccount(String accountNumber, String holderName, double openingBalance) {
        super(accountNumber, holderName, openingBalance);
    }

    @Override
    public String getAccountType() {
        return "SAVINGS";
    }

    @Override
    public double getMinimumBalance() {
        return MIN_BALANCE;
    }

    public double calculateInterest() {
        return getBalance() * INTEREST_RATE;
    }
}
