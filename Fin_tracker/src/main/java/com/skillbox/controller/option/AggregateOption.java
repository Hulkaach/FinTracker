package com.skillbox.controller.option;


public enum AggregateOption implements MenuOption {
    // TODO: исправьте реализацию перечисления для выбора полей группировки по образцу класса SearchOption
    CALCULATE_SUM("подсчёт суммы"),
    CALCULATE_AVERAGE("подсчёт среднего значения"),
    CALCULATE_QUANTITY("подсчёт количества");

    private final String name;

    AggregateOption(String name) {
        this.name = name;
    }

    public static AggregateOption of(int option) {
        return OptionUtils.of(AggregateOption.class, option);
    }

    @Override
    public int getOption() {
        return ordinal();
    }

    @Override
    public String getName() {
        return this.name;
    }
}
