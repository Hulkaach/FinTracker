package com.skillbox;

import com.skillbox.controller.MainMenuController;
import com.skillbox.data.model.transactions.TaxableTransactions;
import com.skillbox.data.repository.AccountRepository;
import com.skillbox.data.repository.AnalyticRepository;
import com.skillbox.data.repository.TransactionRepository;
import com.skillbox.exception.MainClassCountArgumentException;
import com.skillbox.service.FileAccountRepository;
import com.skillbox.service.FileTransactionRepository;
import com.skillbox.service.Service;
import com.skillbox.service.TransactionService;

import java.io.File;
import java.nio.file.Paths;

public class Application {

    public static void main(String[] args) throws MainClassCountArgumentException {
        if (args.length < 3) {
            // TODO: создайте собственное исключение для обработки этой бизнес-ошибки
            throw new MainClassCountArgumentException(
                    "Необходимо указать имена файлов для входных данных аккаунтов и транзакций, а также для выходного файла.");
        }

        // имя входного файла с информацией об аккаунтах (accounts.txt в корне проекта)
        String accountFilename = args[0];
        // имя входного файла с информацией о транзакциях (transactions.txt в корне проекта)
        String transactionFilename = args[1];
        // имя выходного файла для записи результата (analytics.txt - нужно создать и добавить в аргументы)
        String outputFilename = args[2];

        // TODO: исправьте инициализацию сервисов
        AccountRepository accountReader = new FileAccountRepository(accountFilename);
        TransactionRepository transactionReader = new FileTransactionRepository(transactionFilename);
        TransactionService transactionService = new Service(new FileAccountRepository(accountFilename), new FileTransactionRepository(transactionFilename));
        AnalyticRepository saver = null;

        new MainMenuController(transactionService, saver).start();
    }
}