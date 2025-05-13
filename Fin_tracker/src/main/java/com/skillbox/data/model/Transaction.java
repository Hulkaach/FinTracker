package com.skillbox.data.model;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Getter
@Setter
/**
 * Абстрактный класс, представляющий собой транзакцию
 */
// TODO: Реализуйте абстрактный класс
public abstract class Transaction {
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ISO_DATE_TIME;//удалить
    private int accountId;
    private int transactionId; //должен быть уникальным
    private LocalDateTime timeTransaction;
    private String categoryTransaction;
    private BigDecimal sumTransaction; //может быть как положительной так и отрицательной
    private String typeTransactions; //Тип транзакции — текстовое поле, характеризующее транзакцию.


}
