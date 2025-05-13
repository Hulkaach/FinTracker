package com.skillbox.data.model.transactions;

import com.skillbox.data.model.CurrencyConvertible;
import com.skillbox.data.model.Transaction;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ForeignCurrencyTransactions extends Transaction implements CurrencyConvertible {
    private double foreignCurrency;

    @Override
    public BigDecimal convertToBaseCurrency(BigDecimal amount) {
        return amount.multiply(BigDecimal.valueOf(foreignCurrency));
    }
}
