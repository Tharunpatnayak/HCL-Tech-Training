
package com.banking.account;

import com.banking.exception.InsufficientBalanceException;

public class CurrentAccount extends Account {

    private double overdraftLimit;

    public CurrentAccount(String accountHolder, double balance,
                          double overdraftLimit) {
        super(accountHolder, balance);
        this.overdraftLimit = overdraftLimit;
    }
    
    @Override
    public void withdraw(double amount)
            throws InsufficientBalanceException {

        if (amount <= 0) {
            throw new InsufficientBalanceException(
                    "Withdrawal amount must be positive.");
        }

        if (getBalance() - amount < -overdraftLimit) {
            throw new InsufficientBalanceException(
                    "Overdraft limit exceeded.");
        }

        updateBalance(getBalance() - amount);
        
        System.out.println("Current account withdrawal successful.");
    }


    @Override
    public String toString() {
        return super.toString() +
               "\nAccount Type: Current Account" +
               "\nOverdraft Limit: " + overdraftLimit;
    }
}
