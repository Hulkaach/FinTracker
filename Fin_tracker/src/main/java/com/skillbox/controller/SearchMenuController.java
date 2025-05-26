package com.skillbox.controller;

import com.skillbox.controller.dto.TransactionFilterDto;
import com.skillbox.controller.option.SearchOption;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Консольный контроллер для управления навигацией по функционалу поиска транзакций.
 */
public class SearchMenuController extends AbstractMenuController<SearchOption> {

    public SearchMenuController() {
        super(SearchOption.class, "Выберите способ поиска транзакции");
    }

    public TransactionFilterDto getTransactionFilter() {
        TransactionFilterDto filter = new TransactionFilterDto();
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
        System.out.println("Введите комментарий:");
        String input = scanner.nextLine().trim();
        if (!input.isBlank()) {
            filter.setComment(input);
        }
        return filter;
    }

    private TransactionFilterDto inputAmount(TransactionFilterDto filter) {
        System.out.print("Введите минимальную сумму: ");
        String minAmount = scanner.nextLine().trim();
        if (!minAmount.isBlank()) {
            filter.setMinAmount(new BigDecimal(minAmount));
        }

        System.out.print("\nВведите максимальную сумму: ");
        String maxAmount = scanner.nextLine().trim();
        if (!maxAmount.isBlank()) {
            filter.setMaxAmount(new BigDecimal(maxAmount));
        }
        return filter;
    }

    private TransactionFilterDto inputDates(TransactionFilterDto filter) {
        filter.setStartDate(inputDate("Введите начальную дату (формат: yyyy-MM-dd): "));
        filter.setEndDate(inputDate("Введите конечную дату (формат: yyyy-MM-dd): "));
        return filter;
    }

    private LocalDate inputDate(String message) {
        while (true) {
            System.out.println(message);
            String input = scanner.nextLine().trim();
            try {
                return LocalDate.parse(input, DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                System.out.println("Некорректный формат даты. Введите еще раз в формате yyyy-MM-dd");
            }
        }
    }

    private TransactionFilterDto inputCategory(TransactionFilterDto filter) {
        System.out.println("Введите категорию для фильтрации:");
        String input = scanner.nextLine().trim();
        if (!input.isBlank()) {
            filter.setCategory(input);
        }
        return filter;
    }
}