package com.financeapp.service;


import com.financeapp.model.FinancialRecord;
import com.financeapp.repository.RecordRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DashboardService {

    private final RecordRepository repo;

    public DashboardService(RecordRepository repo) {
        this.repo = repo;
    }

    public double totalIncome() {
        return repo.findAll().stream()
                .filter(r -> r.getType().equals("INCOME"))
                .mapToDouble(FinancialRecord::getAmount)
                .sum();
    }

    public double totalExpense() {
        return repo.findAll().stream()
                .filter(r -> r.getType().equals("EXPENSE"))
                .mapToDouble(FinancialRecord::getAmount)
                .sum();
    }
}