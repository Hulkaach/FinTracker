package com.skillbox.controller;

import com.skillbox.controller.option.AggregateOption;

/*
для выбора способа агрегации
 */
public class AggregateMenuController extends AbstractMenuController<AggregateOption> {
    public AggregateMenuController() {
        super(AggregateOption.class, "Выберите способ агрегации транзакций:");
    }

    public AggregateOption getAggregationOption() {
        return selectMenu();
    }
}
