package com.skillbox.data.repository;

import com.skillbox.data.model.Analytic;
/*
Вам нужно самостоятельно
реализовать эти интерфейсы и добавить необходимый функционал в абстрактные
классы
 */
/**
 * Интерфейс для сохранения аналитики
 */
public interface AnalyticRepository {

    /**
     * Сохраняет аналитику, добавляя ее к уже существующим записям.
     *
     * @param analytic данные аналитики.
     */
    void save(Analytic analytic);
}
