package com.skillbox.data.model;

import lombok.Getter;
import lombok.Setter;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

@Setter
@Getter
/**
 * Класс, хранящий результаты расчета аналитики транзакций
 */
public class Analytic {
    private LocalDateTime date;
    private String groupOption;
    private String aggregateOption;
    private String filter;
    private Map<String, Object> data;

    private String consoleView() {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("===================================\n");
        stringBuilder.append("Дата: ").append(date.format(dtf)).append("\n");
        stringBuilder.append("Имя: ").append(groupOption).append(" (")
                .append(aggregateOption).append(" )").append("\n");
        stringBuilder.append("Фильтр: ").append(filter).append("\n");
        stringBuilder.append("-----------------------------------\n");
        stringBuilder.append("Аналитика: \n");
        data.forEach((k, v) -> stringBuilder.append(k).append(": ").append(v).append("\n"));
        return stringBuilder.toString();
    }

    public void saveJson(String filename) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{\n");
        stringBuilder.append("date: [").append(dateArray()).append("},\n");
        stringBuilder.append("groupOption: ").append(groupOption).append(",\n");
        stringBuilder.append("aggregateOption: ").append(aggregateOption).append(",\n");
        stringBuilder.append("filter: ").append(filter).append(",\n");
        for (Map.Entry<String, Object> entry : data.entrySet()) {
            stringBuilder.append("\"").append(entry.getKey()).append("\" : ")
                    .append(entry.getValue()).append(",\n");
        }

        try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(filename))) {
            bufferedWriter.write(stringBuilder.toString());
            System.out.println("Аналитика сохранена");
        } catch (IOException e) {
            System.out.println("Не удалось сохранить аналитику " + e.getMessage());
        }
    }

    private String dateArray() {
        return String.join(",",
                String.valueOf(date.getYear()),
                String.valueOf(date.getMonthValue()),
                String.valueOf(date.getDayOfMonth()),
                String.valueOf(date.getHour()),
                String.valueOf(date.getMinute()),
                String.valueOf(date.getSecond()),
                String.valueOf(date.getNano()));
    }

    @Override
    public String toString() {
        return consoleView();
    }
}