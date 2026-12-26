
package com.banking.account;

import com.banking.exception.InsufficientBalanceException;

public class SalaryAccount extends Account {

    private double minimumBalance;

    public SalaryAccount(String accountHolder, double balance,
                         double minimumBalance) {
        super(accountHolder, balance);
        this.minimumBalance = minimumBalance;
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

        System.out.println("Salary account withdrawal successful.");
    }

    @Override
    public String toString() {
        return super.toString() +
               "\nAccount Type: Salary Account" +
               "\nMinimum Balance: " + minimumBalance;
    }
}
