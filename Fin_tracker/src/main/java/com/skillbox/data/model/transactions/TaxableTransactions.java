package com.skillbox.data.model.transactions;
/*
Taxable — одно поле: число, обозначающее процентную ставку налога.
Необходимо рассчитать налог и вычесть его из исходной суммы транзакции.
 */

import com.skillbox.data.model.Taxable;
import com.skillbox.data.model.Transaction;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class TaxableTransactions extends Transaction implements Taxable {
    private double tax;

    public TaxableTransactions() {//todo проверить
        super.setCategoryTransaction("Taxable");
    }

    @Override
    public BigDecimal calculateTax() {
        return super.getSumTransaction().multiply(BigDecimal.valueOf(1 - (tax / 100)));
    }
}
