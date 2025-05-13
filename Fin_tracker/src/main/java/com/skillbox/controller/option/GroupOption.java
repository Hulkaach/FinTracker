package com.skillbox.controller.option;

public enum GroupOption implements MenuOption {
    // TODO: исправьте реализацию перечисления для выбора полей группировки по образцу класса SearchOption

    EXIT("вернуться назад (без группировки)"),
    GROUP_BY_MONTH("группировать по месяцам"),
    GROUP_BY_YEAR("группировать по годам"),
    GROUP_BY_DAY_A_WEEK("группировать по дню недели"),
    GROUP_BY_CATEGORY("группировать по категории"),
    CALCULATE_INCOME_AND_EXPENSES("считать доходы и расходы"), //«Доход» (сумма транзакции больше нуля) или «Расход» (сумма транзакции меньше нуля)
    GROUP_BY_ACCOUNT_TYPE("группировать по типу счёта"), //0 — текущий, 1 — сберегательный, 2 — кредитный счёт.
    GROUP_BY_USER_ID("группировать по ID пользователя");

    private final String name;

    GroupOption(String name) {
        this.name = name;
    }

    public static GroupOption of(int option) {
        return OptionUtils.of(GroupOption.class, option);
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
