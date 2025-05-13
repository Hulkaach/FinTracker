package com.skillbox.data.model;

import lombok.AllArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@AllArgsConstructor
/**
 * Класс представляющий собой счет в банке
 */
// TODO: Исправьте этот класс, он не должен быть абстрактным
public class Account implements AccountInfo, BalanceOperations, AccountStatement {
    private int accountId;
    private AccountType accountType;
    private int userId;
    private BigDecimal balance;
    private List<Transaction> transactions;


    @Override
    public int getAccountId() {
        return this.accountId;
    }

    @Override
    public int getUserId() {
        return this.userId;
    }

    @Override
    public AccountType getAccountType() {
        return this.accountType;
    }

    @Override
    public List<Transaction> getTransactions() {
        return transactions; // List.of() - изначальный код
    }

    @Override
    public BigDecimal getBalance() {
        return this.balance;
    }

    @Override
    public void addTransaction(Transaction transaction) {
        this.transactions.add(transaction);
    }


}
