
package com.banking.account;

import com.banking.exception.InsufficientBalanceException;

public class SavingsAccount extends Account {

    private double minimumBalance;
    private double interestRate;

    public SavingsAccount(String accountHolder, double balance,
                          double minimumBalance, double interestRate) {
        super(accountHolder, balance);
        this.minimumBalance = minimumBalance;
        this.interestRate = interestRate;
    }

    @Override
    public void withdraw(double amount)
            throws InsufficientBalanceException {

        if (amount <= 0) {
            throw new InsufficientBalanceException(
                    "Withdrawal amount must be positive.");
        }

        if (getBalance() - amount < minimumBalance) {
            throw new InsufficientBalanceException(
                    "Minimum balance must be maintained.");
        }
        
        updateBalance(getBalance() - amount);

        System.out.println("Savings account withdrawal successful.");
    }

    public double calculateInterest() {
        return getBalance() * interestRate / 100;
    }

    @Override
    public String toString() {
        return super.toString() +
               "\nAccount Type: Savings Account" +
               "\nMinimum Balance: " + minimumBalance +
               "\nInterest Rate: " + interestRate + "%" +
               "\nInterest Amount: " + calculateInterest();
    }
}
