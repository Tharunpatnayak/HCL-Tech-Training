
package com.banking.service;

import com.banking.account.Account;
import com.banking.repository.AccountRepository;
import com.banking.exception.*;

public class AccountService {

    private AccountRepository<Account> repository;
    private TransactionService transactionService;

    public AccountService(AccountRepository<Account> repository) {
        this.repository = repository;
        this.transactionService = new TransactionService();
    }

    public void createAccount(Account account) {
        repository.addAccount(account);
    }

    public Account findAccount(String accountNumber)
            throws InvalidAccountException {

        Account account = repository.findAccount(accountNumber);

        if (account == null) {
            throw new InvalidAccountException("Account not found.");
        }

        return account;
    }

    public void deposit(String accountNumber, double amount)
            throws InvalidAccountException {

        Account account = findAccount(accountNumber);

        if (amount <= 0) {
            System.out.println("Invalid deposit amount.");
            return;
        }

        account.deposit(amount);

        transactionService.addTransaction(
                new com.banking.transaction.Transaction(
                        accountNumber, "DEPOSIT", amount));
    }

    public void withdraw(String accountNumber, double amount)
            throws InvalidAccountException,
                   InsufficientBalanceException {

        Account account = findAccount(accountNumber);

        account.withdraw(amount);

        transactionService.addTransaction(
                new com.banking.transaction.Transaction(
                        accountNumber, "WITHDRAWAL", amount));
    }

    public void transfer(String fromAccount, String toAccount,
                         double amount)
            throws InvalidAccountException,
                   InsufficientBalanceException {

        Account source = findAccount(fromAccount);
        Account destination = findAccount(toAccount);

        if (fromAccount.equals(toAccount)) {
            System.out.println("Cannot transfer to the same account.");
            return;
        }

        source.withdraw(amount);
        destination.deposit(amount);

        transactionService.addTransaction(
                new com.banking.transaction.Transaction(
                        fromAccount, "TRANSFER DEBIT", amount));

        transactionService.addTransaction(
                new com.banking.transaction.Transaction(
                        toAccount, "TRANSFER CREDIT", amount));

        System.out.println("Fund transfer successful.");
    }

    public void transfer(String fromAccount, String toAccount,
                         double amount, String remarks)
            throws InvalidAccountException,
                   InsufficientBalanceException {

        System.out.println("Transfer Remarks: " + remarks);

        transfer(fromAccount, toAccount, amount);
    }

    public TransactionService getTransactionService() {
        return transactionService;
    }
}
