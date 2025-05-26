package com.skillbox.data.model;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
/**
 * Абстрактный класс, представляющий собой транзакцию
 */
public abstract class Transaction {
    private int accountId;
    private int transactionId;
    private LocalDateTime timeTransaction;
    private String categoryTransaction;
    private BigDecimal sumTransaction;
    private String typeTransactions;
}