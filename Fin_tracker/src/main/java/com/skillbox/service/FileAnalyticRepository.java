package com.skillbox.service;

import com.skillbox.data.model.Analytic;
import com.skillbox.data.repository.AnalyticRepository;

public class FileAnalyticRepository implements AnalyticRepository {
    private final String outputFilename;

    public FileAnalyticRepository(String outputFilename) {
        this.outputFilename = outputFilename;
    }

    @Override
    public void save(Analytic analytic) {
        analytic.saveJson(outputFilename);
    }
}