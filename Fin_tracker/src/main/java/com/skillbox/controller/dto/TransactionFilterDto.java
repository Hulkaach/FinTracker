package com.skillbox.controller.dto;

import com.skillbox.data.model.Commentable;
import com.skillbox.data.model.Recurring;
import com.skillbox.data.model.Transaction;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.function.Predicate;

@Setter
@Getter
/**
 * Класс для хранения фильтра по транзакциям.
 */
public class TransactionFilterDto {

    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal minAmount;
    private BigDecimal maxAmount;
    private String category;
    private String comment;

    /**
     * Создает предикат для фильтрации транзакций по диапазону дат. Также вернет те Recurring транзакции, которые будут
     * или были выполнены в указанный диапазон дат
     *
     * @return Предикат для фильтрации транзакций по диапазону дат.
     */
    private Predicate<Transaction> datePredicate() {
        return transaction -> {
            LocalDateTime date = transaction.getTimeTransaction(); // TODO: здесь необходимо получить дату транзакции
            LocalDateTime start = startDate == null ? null : startDate.atStartOfDay();
            LocalDateTime end = endDate == null ? null : endDate.atStartOfDay();
            return (start == null || !date.isBefore(start)) &&
                    (end == null || !date.isAfter(end))
                    || (transaction instanceof Recurring && ((Recurring) transaction).isExecutedBetween(start, end));
        };
    }

    /**
     * Создает предикат для фильтрации транзакций по комментарию или его части. Фильтруются только транзакции,
     * имплементирующие интерфейс Commentable. Если токен пустой или null, то возвращается предикат, который всегда
     * вернет true
     *
     * @return Предикат для фильтрации транзакций по комментарию.
     */
    private Predicate<Transaction> commentPredicate() {
        // TODO: реализуйте метод, возвращающий предикат для фильтрации транзакций по комментарию
        if (comment == null || comment.isEmpty()) {
            return transaction -> true;
        }
        return transaction -> {
            if (transaction instanceof Commentable) {
                List<String> comments = ((Commentable) transaction).getComments();
                return comments.stream().anyMatch(comment -> comment.toLowerCase().contains(comment.toLowerCase()));
            }
            return false;
        };
    }

    /**
     * Создает предикат для фильтрации транзакций по диапазону суммы.
     *
     * @return Предикат для фильтрации транзакций по диапазону суммы.
     */
    private Predicate<Transaction> amountPredicate() {
        // TODO: реализуйте метод, возвращающий предикат для фильтрации транзакций по диапазону суммы
        return transaction -> {
            return (minAmount == null || transaction.getSumTransaction().compareTo(minAmount) >= 0)
                    && (maxAmount == null || transaction.getSumTransaction().compareTo(maxAmount) <= 0);
        };
    }

    /**
     * Создает предикат для фильтрации транзакций по категории.
     *
     * @return Предикат для фильтрации транзакций по категории.
     */
    private Predicate<Transaction> categoryPredicate() {
        // TODO: реализуйте метод, возвращающий предикат для фильтрации транзакций по категории
        if (category == null || category.isEmpty()) {
            return transaction -> true;
        }
        return transaction -> transaction.getCategoryTransaction().equalsIgnoreCase(category);
    }

    /**
     * Собирает предикат для фильтрации транзакции.
     *
     * @return Предикат для фильтрации транзакции.
     */
    public Predicate<Transaction> buildPredicate() {
        return categoryPredicate()
                .and(amountPredicate())
                .and(commentPredicate())
                .and(datePredicate());
    }
}
