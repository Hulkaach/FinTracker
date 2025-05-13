package com.skillbox.service;

import com.skillbox.data.model.Transaction;
import com.skillbox.data.repository.TransactionRepository;

import java.util.List;

public class FileTransactionRepository implements TransactionRepository {
    private final String filename;

    public FileTransactionRepository(String filename) {
        this.filename = filename;
    }

    @Override
    public List<Transaction> readAll() {
        return new TransactionParser().parse(filename);
    }
}
