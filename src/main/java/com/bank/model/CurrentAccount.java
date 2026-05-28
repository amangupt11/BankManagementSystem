package com.bank.model;

/**
 * Current account - no interest, no minimum balance (suited for businesses).
 * Demonstrates INHERITANCE and POLYMORPHISM.
 */
public class CurrentAccount extends Account {

    private static final double MIN_BALANCE = 0.0;

    public CurrentAccount(String accountNumber, String holderName, double openingBalance) {
        super(accountNumber, holderName, openingBalance);
    }

    @Override
    public String getAccountType() {
        return "CURRENT";
    }

    @Override
    public double getMinimumBalance() {
        return MIN_BALANCE;
    }
}
