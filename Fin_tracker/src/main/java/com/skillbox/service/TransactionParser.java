package com.skillbox.service;

import com.skillbox.data.model.RecurrencePattern;
import com.skillbox.data.model.Transaction;
import com.skillbox.data.model.transactions.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TransactionParser {

    public List<Transaction> parse(String path) {
        List<Transaction> transactionList = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                Transaction transaction = parseTransaction(line);
                if (transaction == null) {
                    System.err.println("Ошибка при чтении строки " + line);//todo сделать свой
                } else {
                    transactionList.add(transaction);
                }
            }
        } catch (IOException ex) {
            throw new RuntimeException("Ошибка при чтении файла " + ex);//todo сделать свой
        }
        return transactionList;
    }

    private Transaction parseTransaction(String inputLine) {
        try {
            String[] oneTransaction = inputLine.split(",", 7);
            if (oneTransaction.length < 6) {
                System.err.println("Неверный формат строки транзакции, слишком мало данных: " + inputLine);
                return null;
            }
            int accountId = Integer.parseInt(oneTransaction[0]);
            int transactionId = Integer.parseInt(oneTransaction[1]);
            LocalDateTime time = LocalDateTime.parse(oneTransaction[2]);
            String category = oneTransaction[3];
            BigDecimal sum = new BigDecimal(oneTransaction[4]);
            String type = oneTransaction[5];
            String additionalMeaning = oneTransaction.length == 7 ? oneTransaction[6] : "";

            Transaction newTransaction;

            switch (type) {
                case "Regular" -> {
                    newTransaction = new RegularTransactions();
                }
                case "Taxable" -> {
                    double tax = Double.parseDouble(additionalMeaning);
                    TaxableTransactions taxableTransactions = new TaxableTransactions();
                    taxableTransactions.setTax(Double.parseDouble(additionalMeaning));
                    newTransaction = taxableTransactions;
                }
                case "Recurrent" -> {
                    String[] recurrentParts = additionalMeaning.split(";");
                    RecurrencePattern pattern = RecurrencePattern.of(recurrentParts[0]);
                    int numberOfTransactionRepetitions = Integer.parseInt(recurrentParts[1]);
                    RecurrentTransactions recurrentTransactions = new RecurrentTransactions();
                    recurrentTransactions.setRecurrencePattern(pattern);
                    recurrentTransactions.setNumberOfTransactionRepetitions(numberOfTransactionRepetitions);
                    newTransaction = recurrentTransactions;
                }
                case "ForeignCurrency" -> {
                    double foreignCurrency = Double.parseDouble(additionalMeaning);
                    ForeignCurrencyTransactions foreignCurrencyTransactions = new ForeignCurrencyTransactions();
                    foreignCurrencyTransactions.setForeignCurrency(foreignCurrency);
                    newTransaction = foreignCurrencyTransactions;
                }
                case "Commentable" -> {
                    String[] comments = additionalMeaning.split(";");
                    CommentableTransactions commentableTransactions = new CommentableTransactions();
                    for (String text : comments) {
                        commentableTransactions.addComment(text);
                    }
                    newTransaction = commentableTransactions;
                }
                default -> {
                    System.err.println("Неизвестная транзакция");
                    return null;
                }
            }
            newTransaction.setAccountId(accountId);
            newTransaction.setTransactionId(transactionId);
            newTransaction.setTimeTransaction(time);
            newTransaction.setCategoryTransaction(category);
            newTransaction.setSumTransaction(sum);
            newTransaction.setTypeTransactions(type);

            return newTransaction;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
