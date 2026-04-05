package com.financeapp.controller;

import com.financeapp.service.DashboardService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService service;

    public DashboardController(DashboardService service) {
        this.service = service;
    }

    
    @PreAuthorize("hasAnyRole('ADMIN','ANALYST')")
    @GetMapping
    public Map<String, Object> summary() {

        Map<String, Object> data = new HashMap<>();

        double income = service.totalIncome();
        double expense = service.totalExpense();
        double balance = income - expense;

        data.put("totalIncome", income);
        data.put("totalExpense", expense);
        data.put("netBalance", balance);

        return data;
    }
}