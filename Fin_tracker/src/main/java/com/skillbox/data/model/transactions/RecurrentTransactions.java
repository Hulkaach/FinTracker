package com.skillbox.data.model.transactions;

import com.skillbox.data.model.RecurrencePattern;
import com.skillbox.data.model.Recurring;
import com.skillbox.data.model.Transaction;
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
        return dateTime.plus(recurrencePattern.getDuration());
    }

    @Override
    public LocalDateTime getPreviousOccurrence(LocalDateTime dateTime) {
        return dateTime.minus(recurrencePattern.getDuration());
    }

    @Override
    public BigDecimal getTransactionAmount(LocalDateTime dateTime) {
        BigDecimal sumTransaction = super.getSumTransaction();
        LocalDateTime startDate = super.getTimeTransaction();
        int count = 1;
        while (!startDate.isAfter(dateTime) && count < numberOfTransactionRepetitions) {
            startDate = startDate.plus(recurrencePattern.getDuration());
            count++;
        }
        return sumTransaction.multiply(BigDecimal.valueOf(count));
    }

    @Override
    public boolean isExecutedBetween(LocalDateTime startDate, LocalDateTime endDate) {
        LocalDateTime currentDateTime = super.getTimeTransaction();
        return currentDateTime.isAfter(startDate) && currentDateTime.isBefore(endDate);
    }
}
