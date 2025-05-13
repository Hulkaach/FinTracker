package com.skillbox.data.model.transactions;

import com.skillbox.data.model.Transaction;

public class RegularTransactions extends Transaction {
//    String typeTransaction = "Regular";

    public RegularTransactions() {//todo проверить! мне нужно в каждой транзакции свой тип указать типа String
        super.setCategoryTransaction("Regular");
    }
}
