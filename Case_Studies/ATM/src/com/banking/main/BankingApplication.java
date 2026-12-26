
package com.banking.main;

import com.banking.account.*;
import com.banking.customer.Customer;
import com.banking.repository.AccountRepository;
import com.banking.service.*;
import com.banking.transaction.*;
import com.banking.exception.*;
import com.banking.util.TransactionReport;

public class BankingApplication {

    public static void main(String[] args) {

        try {

            // Creating customers
            Customer c1 = new Customer(
                    "Tharun", "tharun@gmail.com", "9876543210");

            Customer c2 = new Customer(
                    "Rahul", "rahul@gmail.com", "9123456780");

            System.out.println("CUSTOMER DETAILS");
            System.out.println(c1);
            System.out.println("----------------------");
            System.out.println(c2);

            // Creating different types of accounts
            SavingsAccount savings = new SavingsAccount(
                    c1.getName(), 20000, 5000, 5);

            CurrentAccount current = new CurrentAccount(
                    c2.getName(), 30000, 10000);

            SalaryAccount salary = new SalaryAccount(
                    c1.getName(), 40000, 2000);

            // Creating repository
            AccountRepository<Account> repository =
                    new AccountRepository<>();

            repository.addAccount(savings);
            repository.addAccount(current);
            repository.addAccount(salary);

            // Creating service object
            AccountService accountService =
                    new AccountService(repository);

            System.out.println("\nALL ACCOUNTS");
            repository.displayAccounts();

            // Deposit operation
            System.out.println("\nDEPOSIT OPERATION");

            accountService.deposit(
                    savings.getAccountNumber(), 5000);

            // Withdrawal operation
            System.out.println("\nWITHDRAWAL OPERATION");

            accountService.withdraw(
                    current.getAccountNumber(), 3000);

            // Fund transfer
            System.out.println("\nFUND TRANSFER");

            accountService.transfer(
                    savings.getAccountNumber(),
                    salary.getAccountNumber(),
                    2000);

            // Overloaded transfer method
            accountService.transfer(
                    salary.getAccountNumber(),
                    current.getAccountNumber(),
                    1000,
                    "Monthly transfer");

            // Interest calculation
            System.out.println("\nSAVINGS ACCOUNT INTEREST");

            System.out.println(
                    "Interest: " + savings.calculateInterest());

            // Exception handling
            System.out.println("\nEXCEPTION HANDLING");

            try {
                accountService.withdraw(
                        savings.getAccountNumber(), 50000);
            } catch (InsufficientBalanceException e) {
                System.out.println(e.getMessage());
            }

            try {
                accountService.deposit("ACC_9999", 1000);
            } catch (InvalidAccountException e) {
                System.out.println(e.getMessage());
            }

            // Transaction history
            TransactionService transactionService =
                    accountService.getTransactionService();

            System.out.println("\nTRANSACTION HISTORY");

            transactionService.displayTransactions();

            // Adding pending transactions
            Transaction t1 = new Transaction(
                    savings.getAccountNumber(), "ATM WITHDRAWAL", 500);

            Transaction t2 = new Transaction(
                    current.getAccountNumber(), "ATM DEPOSIT", 1500);

            transactionService.addPendingTransaction(t1);
            transactionService.addPendingTransaction(t2);

            // Processing pending transactions
            System.out.println("\nPROCESSING PENDING TRANSACTIONS");

            transactionService.processTransactions();

            // Sorting transactions
            System.out.println("\nSORTED TRANSACTION HISTORY");

            transactionService.sortByAmount();
            transactionService.displayTransactions();

            // Generating transaction report
            TransactionReport report = new TransactionReport();

            report.generateReport(
                    transactionService.getTransactions());

            // Sorting accounts
            System.out.println("\nSORTED ACCOUNTS");

            Account[] accounts = {savings, current, salary};

            java.util.Arrays.sort(accounts);

            for (Account account : accounts) {
                System.out.println(account);
            }

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        } finally {

            System.out.println("\nBanking Application Completed.");
        }
    }
}
