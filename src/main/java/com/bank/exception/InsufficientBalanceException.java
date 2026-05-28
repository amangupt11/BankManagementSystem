package com.bank.exception;

/**
 * Custom checked exception for insufficient balance scenarios.
 * Demonstrates CUSTOM EXCEPTIONS in OOP.
 */
public class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}
