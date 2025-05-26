package com.skillbox.data.model.transactions;

import com.skillbox.data.model.RecurrencePattern;
import com.skillbox.data.model.Recurring;
import com.skillbox.data.model.Transaction;
import com.skillbox.exception.DateBeforeFirstTransactionException;
import com.skillbox.exception.EndOfRecurrentTimeException;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
public class RecurrentTransactions extends Transaction implements Recurring {
    private RecurrencePattern recurrencePattern;
    private int numberOfTransactionRepetitions;

    @Override
    public LocalDateTime getNextOccurrence(LocalDateTime dateTime) {
        if (dateTime.isBefore(getTimeTransaction())) {
            return getTimeTransaction();
        }
        LocalDateTime endRecurrent = endPeriodTransaction();
        int countNextPeriod = countPeriodTransaction(dateTime);
        if (dateTime.isBefore(endRecurrent)) {
            return getTimeTransaction().plus(recurrencePattern.getDuration().multipliedBy(countNextPeriod));
        } else {
            throw new EndOfRecurrentTimeException("Истек период выплаты по повторяющейся транзакции");
        }
    }

    @Override
    public LocalDateTime getPreviousOccurrence(LocalDateTime dateTime) {
        if (dateTime.isBefore(getTimeTransaction())) {
            throw new DateBeforeFirstTransactionException("Указанная дата находится раньше первой транзакции. Первая транзакция состоялась " + getTimeTransaction());
        }
        LocalDateTime endRecurrent = endPeriodTransaction();
        int countPeriod = countPeriodTransaction(dateTime);
        if (dateTime.isAfter(endRecurrent)) {
            return endRecurrent;
        } else if (countPeriod == 1) {
            return getTimeTransaction();
        } else {
            return getTimeTransaction().plus(recurrencePattern.getDuration().multipliedBy(countPeriod));
        }
    }

    @Override
    public BigDecimal getTransactionAmount(LocalDateTime dateTime) {
        BigDecimal sumTransaction = getSumTransaction();
        int countPeriod = countPeriodTransaction(dateTime) + 1;
        return sumTransaction.multiply(BigDecimal.valueOf(countPeriod));
    }

    @Override
    public boolean isExecutedBetween(LocalDateTime startDate, LocalDateTime endDate) {
        LocalDateTime endRecurrent = endPeriodTransaction();
        if (startDate.isAfter(endRecurrent) || endDate.isBefore(getTimeTransaction())) {
            return false;
        }
        for (int i = 0; i < numberOfTransactionRepetitions; i++) {
            LocalDateTime tempTime = getTimeTransaction().plus(recurrencePattern.getDuration().multipliedBy(i));
            if (!tempTime.isBefore(startDate) && !tempTime.isAfter(endDate)) {
                return true;
            }
        }
        return false;
    }

    private int countPeriodTransaction(LocalDateTime inputTime) {
        int countPeriod = 1;
        while ((getTimeTransaction().plus(recurrencePattern.getDuration().multipliedBy(countPeriod))).isBefore(inputTime)) {
            countPeriod++;
        }
        return countPeriod;
    }

    private LocalDateTime endPeriodTransaction() {
        return getTimeTransaction().plus(recurrencePattern.getDuration().multipliedBy(numberOfTransactionRepetitions));
    }
}