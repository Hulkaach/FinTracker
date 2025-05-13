package com.skillbox.service;

import com.skillbox.data.model.Account;
import com.skillbox.data.model.AccountType;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class AccountParser {
    public List<Account> parse(String path) {
        System.out.println("Path to file: " + path); //удалить после проверки
        List<Account> accountList = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            for (; ; ) {
                String line = br.readLine();
                if (line == null) {
                    break;
                }
                String[] oneAccount = line.split(",");

                System.out.println("Parsed account: " + line);//удалить после проверки
                System.out.println("Account type: " + oneAccount[1]); //удалить после проверки// Выведет значения accountType


                if (oneAccount.length != 3) {
                    System.err.println("Неверный формат строки аккаунта");
                }

                int accountId = Integer.parseInt(oneAccount[0].trim());
                int accountType = Integer.parseInt(oneAccount[1].trim());//это enum
                int userId = Integer.parseInt(oneAccount[2].trim());
                Account newAccount = new Account(accountId, AccountType.of(accountType), userId, BigDecimal.ZERO, new ArrayList<>());

                accountList.add(newAccount);
            }
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }


        return accountList;
    }


}
