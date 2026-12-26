
package com.banking.repository;

import java.util.HashMap;
import java.util.Map;
import com.banking.account.Account;

public class AccountRepository<T extends Account> {

    private Map<String, T> accounts = new HashMap<>();

    public void addAccount(T account) {
        accounts.put(account.getAccountNumber(), account);
        System.out.println("Account added successfully.");
    }

    public T findAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }

    public void deleteAccount(String accountNumber) {
        if (accounts.remove(accountNumber) != null) {
            System.out.println("Account deleted successfully.");
        } else {
            System.out.println("Account not found.");
        }
    }

    public void displayAccounts() {
        for (T account : accounts.values()) {
            System.out.println(account);
            System.out.println("----------------------");
        }
    }
}
