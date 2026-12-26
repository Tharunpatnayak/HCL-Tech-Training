
package com.banking.account;

import com.banking.transaction.TransactionOperations;
import com.banking.exception.InsufficientBalanceException;

public abstract class Account
        implements TransactionOperations, Comparable<Account> {

    private static int count = 3000;

    private final String accountNumber;
    private String accountHolder;
    private double balance;

    public Account(String accountHolder, double balance) {
        this.accountNumber = "ACC_" + (++count);
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }
    
    @Override
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount.");
            return;
        }

        balance += amount;
        System.out.println("Amount deposited successfully.");
    }

    protected void updateBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public abstract void withdraw(double amount)
            throws InsufficientBalanceException;

    @Override
    public int compareTo(Account account) {
        return this.accountNumber.compareTo(account.accountNumber);
    }

    @Override
    public String toString() {
        return "\nAccount Number: " + accountNumber +
               "\nAccount Holder: " + accountHolder +
               "\nBalance: " + balance;
    }
}