package com.financeapp.service;

import com.financeapp.model.FinancialRecord;
import com.financeapp.repository.RecordRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecordService {

    private final RecordRepository repo;

    public RecordService(RecordRepository repo) {
        this.repo = repo;
    }

    
    public FinancialRecord save(FinancialRecord record) {
        return repo.save(record);
    }

   
    public List<FinancialRecord> getAll() {
        return repo.findAll();
    }

    
    public void delete(Long id) {
        repo.deleteById(id);
    }

    
    public List<FinancialRecord> filterByType(String type) {
        return repo.findByType(type);
    }
}