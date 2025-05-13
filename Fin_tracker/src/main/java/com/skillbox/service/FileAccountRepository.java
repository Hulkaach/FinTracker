package com.skillbox.service;

import com.skillbox.data.model.Account;
import com.skillbox.data.repository.AccountRepository;

import java.util.List;

public class FileAccountRepository implements AccountRepository {
    private final String filename;

    public FileAccountRepository(String filename) {
        this.filename = filename;
    }

    @Override
    public List<Account> readAll() {
        return new AccountParser().parse(filename);
    }
}
