package com.skillbox.service;

import com.skillbox.data.model.Account;
import com.skillbox.data.model.Transaction;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class AccountService {

    public List<Account> linkTransactionsToAccount(List<Account> initialAccountList, List<Transaction> transactionList) {
        Map<Integer, Account> accountMap = tempMap(initialAccountList);
        for (Transaction transaction : transactionList) {
            Account account = accountMap.get(transaction.getAccountId());
            if (account != null) {
                account.addTransaction(transaction);
            } else {
                System.err.println("Аккаунт не найден для транзакции ID: " + transaction.getTransactionId());
            }
        }
        return new ArrayList<>(accountMap.values());
    }

    private Map<Integer, Account> tempMap(List<Account> accountList) {
        Map<Integer, Account> accountMap = new HashMap<>();
        for (Account acc : accountList) {
            accountMap.put(acc.getAccountId(), acc);
        }
        return accountMap;
    }
}
