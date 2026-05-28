package com.bank.service;

import com.bank.model.Account;
import com.bank.model.CurrentAccount;
import com.bank.model.SavingsAccount;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Singleton service holding all accounts in memory.
 * Separates business logic from UI (good design practice).
 */
public class BankService {

    private static final BankService INSTANCE = new BankService();
    private final Map<String, Account> accounts = new HashMap<>();
    private int nextAccountId = 1001;

    private BankService() {
        // Seed with a couple of demo accounts so the app isn't empty on launch
        createSavingsAccount("Aman Gupta", 5000);
        createCurrentAccount("Demo Business", 2000);
    }

    public static BankService getInstance() {
        return INSTANCE;
    }

    public Account createSavingsAccount(String holderName, double openingBalance) {
        String accNo = "SAV" + nextAccountId++;
        Account acc = new SavingsAccount(accNo, holderName, openingBalance);
        accounts.put(accNo, acc);
        return acc;
    }

    public Account createCurrentAccount(String holderName, double openingBalance) {
        String accNo = "CUR" + nextAccountId++;
        Account acc = new CurrentAccount(accNo, holderName, openingBalance);
        accounts.put(accNo, acc);
        return acc;
    }

    public Account findAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }

    public List<Account> getAllAccounts() {
        return new ArrayList<>(accounts.values());
    }
}
