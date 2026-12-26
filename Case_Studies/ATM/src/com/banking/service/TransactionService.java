
package com.banking.service;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Comparator;
import java.util.List;

import com.banking.transaction.Transaction;

public class TransactionService {

    private List<Transaction> transactions = new ArrayList<>();

    private Queue<Transaction> pendingTransactions = new LinkedList<>();

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    public void displayTransactions() {
        for (Transaction transaction : transactions) {
            System.out.println(transaction);
            System.out.println("----------------------");
        }
    }

    public void addPendingTransaction(Transaction transaction) {
        pendingTransactions.add(transaction);
        System.out.println("Transaction added to pending queue.");
    }

    public void processTransactions() {
        while (!pendingTransactions.isEmpty()) {

            Transaction transaction = pendingTransactions.poll();

            transactions.add(transaction);

            System.out.println("Processed: " +
                               transaction.getTransactionId());
        }
    }

    public void sortByAmount() {
        transactions.sort(
                Comparator.comparingDouble(Transaction::getAmount));

        System.out.println("Transactions sorted by amount.");
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }
}
