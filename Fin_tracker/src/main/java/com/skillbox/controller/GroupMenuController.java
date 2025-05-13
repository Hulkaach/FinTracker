package com.skillbox.controller;

import com.skillbox.controller.option.GroupOption;

/*
для выбора поля группировки транзакций
 */
public class GroupMenuController extends AbstractMenuController<GroupOption> {

    public GroupMenuController() {
        super(GroupOption.class, "Выберите опцию группировки транзакции:");
    }

    public GroupOption getGroupOption() {
        GroupOption groupOption = selectMenu();
        if (groupOption == GroupOption.EXIT) {
            return null;
        }
        return groupOption;
    }
}
