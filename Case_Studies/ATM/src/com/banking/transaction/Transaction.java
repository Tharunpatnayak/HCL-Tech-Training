
package com.banking.transaction;

import java.time.LocalDateTime;

public class Transaction {

    private static int count = 1999;

    private final String transactionId;
    private String accountNumber;
    private String transactionType;
    private double amount;
    private LocalDateTime transactionDate;

    public Transaction(String accountNumber, String transactionType,
                       double amount) {

        this.transactionId = "TRANS_" + (++count);
        this.accountNumber = accountNumber;
        this.transactionType = transactionType;
        this.amount = amount;
        this.transactionDate = LocalDateTime.now();
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }

    @Override
    public String toString() {
        return "\nTransaction ID: " + transactionId +
               "\nAccount Number: " + accountNumber +
               "\nTransaction Type: " + transactionType +
               "\nAmount: " + amount +
               "\nTransaction Date: " + transactionDate;
    }
}
