package com.skillbox;

import com.skillbox.controller.MainMenuController;
import com.skillbox.data.repository.AccountRepository;
import com.skillbox.data.repository.AnalyticRepository;
import com.skillbox.data.repository.TransactionRepository;
import com.skillbox.exception.MainClassCountArgumentException;
import com.skillbox.service.*;

public class Application {

    public static void main(String[] args) throws MainClassCountArgumentException {
        if (args.length < 3) {
            throw new MainClassCountArgumentException(
                    "Необходимо указать имена файлов для входных данных аккаунтов и транзакций, а также для выходного файла.");
        }

        String accountFilename = args[0];
        String transactionFilename = args[1];
        String outputFilename = args[2];

        AccountRepository accountReader = new FileAccountRepository(accountFilename);
        TransactionRepository transactionReader = new FileTransactionRepository(transactionFilename);
        TransactionService transactionService = new Service(accountReader, transactionReader);
        AnalyticRepository saver = new FileAnalyticRepository(outputFilename);

        new MainMenuController(transactionService, saver).start();
    }
}