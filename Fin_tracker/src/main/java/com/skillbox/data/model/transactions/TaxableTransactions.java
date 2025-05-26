package com.skillbox.data.model.transactions;

import com.skillbox.data.model.Taxable;
import com.skillbox.data.model.Transaction;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class TaxableTransactions extends Transaction implements Taxable {
    private double tax;

    @Override
    public BigDecimal calculateTax() {
        return getSumTransaction().multiply(BigDecimal.valueOf(1 - (tax / 100)));
    }
}