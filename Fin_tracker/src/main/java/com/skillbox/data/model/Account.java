package com.skillbox.data.model;

import lombok.AllArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@AllArgsConstructor
/**
 * Класс представляющий собой счет в банке
 */
public class Account implements AccountInfo, BalanceOperations, AccountStatement {
    private int accountId;
    private AccountType accountType;
    private int userId;
    private BigDecimal balance;
    private List<Transaction> transactions;


    @Override
    public int getAccountId() {
        return accountId;
    }

    @Override
    public int getUserId() {
        return userId;
    }

    @Override
    public AccountType getAccountType() {
        return accountType;
    }

    @Override
    public List<Transaction> getTransactions() {
        return transactions;
    }

    @Override
    public BigDecimal getBalance() {
        return balance;
    }

    @Override
    public void addTransaction(Transaction transaction) {
        this.transactions.add(transaction);
    }
}