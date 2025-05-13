package com.skillbox.controller;

import com.skillbox.controller.dto.TransactionFilterDto;
import com.skillbox.controller.option.SearchOption;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

/**
 * Консольный контроллер для управления навигацией по функционалу поиска транзакций.
 */
public class SearchMenuController extends AbstractMenuController<SearchOption> {

    public SearchMenuController() {
        super(SearchOption.class, "Выберите способ поиска транзакции");
    }

    public TransactionFilterDto getTransactionFilter() {
        TransactionFilterDto filter = new TransactionFilterDto();
        Scanner scanner = new Scanner(System.in);
        while (true) {
            SearchOption option = selectMenu();
            switch (option) {
                case EXIT:
                    return filter;
                case ALL_TRANSACTION:
                    return new TransactionFilterDto();
                case SEARCH_BY_CATEGORY:
                    filter = inputCategory(filter);
                    break;
                case SEARCH_BY_DATES:
                    filter = inputDates(filter);
                    break;
                case SEARCH_BY_AMOUNT:
                    filter = inputAmount(filter);
                    break;
                case SEARCH_BY_COMMENT:
                    filter = inputComment(filter);
                    break;
                default:
                    throw new IllegalStateException("Unexpected value: " + option);
            }
        }
    }

    private TransactionFilterDto inputComment(TransactionFilterDto filter) {
        // TODO: добавить ввод комментария
        System.out.println("Введите комментарий:");
        String input = scanner.nextLine().trim();
        if (!input.isBlank()) {
            filter.setComment(input);
        }
        return filter;
    }

    private TransactionFilterDto inputAmount(TransactionFilterDto filter) {
        // TODO: добавить ввод и валидацию минимальной и максимальной суммы транзакции
        System.out.print("Введите минимальную сумму: ");
        String minAmount = scanner.nextLine().trim();
        if (!minAmount.isBlank()) {
            filter.setMinAmount(new BigDecimal(minAmount));
        }

        System.out.print("Введите максимальную сумму: ");
        String maxAmount = scanner.nextLine().trim();
        if (!maxAmount.isBlank()) {
            filter.setMaxAmount(new BigDecimal(maxAmount));
        }
        return filter;
    }

    private TransactionFilterDto inputDates(TransactionFilterDto filter) {
        // TODO: добавить ввод и валидацию дат
        System.out.println("Введите начальную дату (формат: yyyy-MM-dd): ");
        String startDate = scanner.nextLine().trim();
        if (!startDate.isBlank()) {
            filter.setStartDate(LocalDate.parse(startDate, DateTimeFormatter.ISO_LOCAL_DATE));
        }

        System.out.println("Введите конечную дату (формат: yyyy-MM-dd): ");
        String endDate = scanner.nextLine().trim();
        if (!endDate.isBlank()) {
            filter.setEndDate(LocalDate.parse(endDate, DateTimeFormatter.ISO_LOCAL_DATE));
        }
        return filter;
    }

    private TransactionFilterDto inputCategory(TransactionFilterDto filter) {
        // TODO: добавить ввод категории
        System.out.println("Введите категорию для фильтрации:");
        String input = scanner.nextLine().trim();
        if (!input.isBlank()) {
            filter.setCategory(input);
        }
        return filter;
    }
}