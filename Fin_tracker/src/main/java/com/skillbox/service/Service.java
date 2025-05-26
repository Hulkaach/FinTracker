package com.skillbox.service;

import com.skillbox.controller.dto.TransactionFilterDto;
import com.skillbox.controller.option.AggregateOption;
import com.skillbox.controller.option.GroupOption;
import com.skillbox.data.model.Account;
import com.skillbox.data.model.Analytic;
import com.skillbox.data.model.Transaction;
import com.skillbox.data.repository.AccountRepository;
import com.skillbox.data.repository.TransactionRepository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Service implements TransactionService {
    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final AccountService accountService = new AccountService();

    public Service(AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    @Override
    public Analytic calculateAnalytics(TransactionFilterDto transactionFilter, GroupOption groupOption, AggregateOption aggregateOption) {
        if (transactionFilter == null) {
            transactionFilter = new TransactionFilterDto();
        }
        if (groupOption == null) {
            groupOption = GroupOption.NONE;
        }
        if (aggregateOption == null) {
            aggregateOption = AggregateOption.CALCULATE_SUM;
        }

        List<Account> accountList = accountRepository.readAll();
        List<Transaction> transactionList = transactionRepository.readAll();
        accountList = accountService.linkTransactionsToAccount(accountList, transactionList);

        List<Transaction> filteredTransactions = accountList.stream()
                .flatMap(acc -> acc.getTransactions().stream())
                .filter(transactionFilter.buildPredicate())
                .collect(Collectors.toList());

        Function<Transaction, String> groupingFunction = getGroupingFunction(groupOption, accountList);

        Map<String, Object> data;
        if (groupOption == GroupOption.NONE) {
            BigDecimal aggregatedValue = switch (aggregateOption) {
                case CALCULATE_SUM -> filteredTransactions.stream()
                        .map(Transaction::getSumTransaction)
                        .reduce(BigDecimal.ZERO, BigDecimal::add);
                case CALCULATE_AVERAGE -> {
                    BigDecimal sum = filteredTransactions.stream()
                            .map(Transaction::getSumTransaction)
                            .reduce(BigDecimal.ZERO, BigDecimal::add);
                    BigDecimal avg = sum.divide(BigDecimal.valueOf(filteredTransactions.size()), 2, RoundingMode.HALF_UP);
                    yield avg;
                }
                case CALCULATE_QUANTITY -> BigDecimal.valueOf(filteredTransactions.size());
                default -> BigDecimal.ZERO;
            };
            data = Map.of("Общая сумма по всем транзакциям", aggregatedValue);
        } else {
            data = switch (aggregateOption) {
                case CALCULATE_SUM -> {
                    Map<String, BigDecimal> result = new HashMap<>();
                    for (Transaction transaction : filteredTransactions) {
                        String key = groupingFunction.apply(transaction);
                        BigDecimal sum = result.getOrDefault(key, BigDecimal.ZERO);
                        result.put(key, sum.add(transaction.getSumTransaction()));
                    }
                    yield new HashMap<>(result);
                }
                case CALCULATE_AVERAGE -> {
                    Map<String, BigDecimal> sums = new HashMap<>();
                    Map<String, Integer> counts = new HashMap<>();
                    for (Transaction transaction : filteredTransactions) {
                        String key = groupingFunction.apply(transaction);
                        sums.put(key, sums.getOrDefault(key, BigDecimal.ZERO).add(transaction.getSumTransaction()));
                        counts.put(key, counts.getOrDefault(key, 0) + 1);
                    }

                    Map<String, Double> result = new HashMap<>();
                    for (String key : sums.keySet()) {
                        BigDecimal total = sums.get(key);
                        int count = counts.get(key);
                        result.put(key, total.divide(BigDecimal.valueOf(count), 2, RoundingMode.HALF_UP).doubleValue());
                    }
                    yield new HashMap<>(result);
                }
                case CALCULATE_QUANTITY -> {
                    Map<String, Long> result = new HashMap<>();
                    for (Transaction transaction : filteredTransactions) {
                        String key = groupingFunction.apply(transaction);
                        result.put(key, result.getOrDefault(key, 0L) + 1);

                    }
                    yield new HashMap<>(result);
                }
                default -> Map.of();
            };
        }

        Analytic analytic = new Analytic();
        analytic.setDate(LocalDateTime.now());
        analytic.setGroupOption(groupOption.getName());
        analytic.setAggregateOption(aggregateOption.getName());
        analytic.setFilter(builderFilterDescription(transactionFilter));
        analytic.setData(data);

        return analytic;
    }

    private Function<Transaction, String> getGroupingFunction(GroupOption option, List<Account> accountList) {
        return switch (option) {
            case GROUP_BY_MONTH -> transaction -> {
                int year = transaction.getTimeTransaction().getYear();
                int month = transaction.getTimeTransaction().getMonthValue();
                return String.format("%d-%02d", year, month);
            };
            case GROUP_BY_YEAR -> transaction -> String.valueOf(transaction.getTimeTransaction().getYear());
            case GROUP_BY_DAY_A_WEEK -> transaction -> transaction.getTimeTransaction().getDayOfWeek().toString();
            case GROUP_BY_CATEGORY -> Transaction::getCategoryTransaction;

            case CALCULATE_INCOME_AND_EXPENSES -> transaction -> {
                return transaction.getSumTransaction().compareTo(BigDecimal.ZERO) >= 0 ? "Доход" : "Расход";
            };
            case GROUP_BY_ACCOUNT_TYPE -> transaction -> {
                Account account = findAccountById(accountList, transaction.getAccountId());
                return account != null ? account.getAccountType().toString() : "UNKNOW";
            };
            case GROUP_BY_USER_ID -> transaction -> {
                Account account = findAccountById(accountList, transaction.getAccountId());
                return account != null ? String.valueOf(account.getUserId()) : "UNKNOW";
            };
            default -> transaction -> "UNKNOW";
        };
    }

    private Account findAccountById(List<Account> accountList, int accountId) {
        return accountList.stream().filter(account -> account.getAccountId() == accountId)
                .findFirst()
                .orElse(null);
    }

    private String builderFilterDescription(TransactionFilterDto dto) {
        StringBuilder stringBuilder = new StringBuilder();
        if (dto.getStartDate() != null) {
            stringBuilder.append("дата от ").append(dto.getStartDate()).append("; ");
        }
        if (dto.getEndDate() != null) {
            stringBuilder.append("дата до ").append(dto.getEndDate()).append("; ");
        }
        if (dto.getMinAmount() != null) {
            stringBuilder.append("сумма от ").append(dto.getMinAmount()).append("; ");
        }
        if (dto.getMaxAmount() != null) {
            stringBuilder.append("сумма до ").append(dto.getMaxAmount()).append("; ");
        }
        if (dto.getCategory() != null && !dto.getCategory().isBlank()) {
            stringBuilder.append("категория ").append(dto.getCategory()).append("; ");
        }
        if (dto.getComment() != null && !dto.getComment().isBlank()) {
            stringBuilder.append("поиск по комментарию ").append(dto.getComment()).append("; ");
        }
        if (stringBuilder.length() == 0) {
            return "нет фильтров";
        }
        return stringBuilder.toString();
    }
}