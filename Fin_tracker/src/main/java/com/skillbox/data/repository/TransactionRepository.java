package com.skillbox.data.repository;

import com.skillbox.data.model.Transaction;
import java.util.List;
/*
Вам нужно самостоятельно
реализовать эти интерфейсы и добавить необходимый функционал в абстрактные
классы
 */
/**
 * Интерфейс для чтения транзакций
 */
public interface TransactionRepository {

    /**
     * Читает все транзакции
     *
     * @return Список транзакций
     */
    List<Transaction> readAll();
}
