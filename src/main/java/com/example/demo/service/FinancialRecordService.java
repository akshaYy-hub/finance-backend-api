package com.example.demo.service;

import com.example.demo.model.FinancialRecord;
import com.example.demo.model.Role;
import com.example.demo.model.User;
import com.example.demo.repository.FinancialRecordRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class FinancialRecordService {

    private final FinancialRecordRepository recordRepository;
    private final UserRepository userRepository;

    public FinancialRecordService(FinancialRecordRepository recordRepository, UserRepository userRepository) {
        this.recordRepository = recordRepository;
        this.userRepository = userRepository;
    }

    
    public FinancialRecord addRecord(FinancialRecord record) {

        if (record.getAmount() <= 0) {
            throw new RuntimeException("Amount must be greater than 0");
        }

        if (record.getUserId() == null) {
            throw new RuntimeException("UserId is required");
        }

        User user = userRepository.findById(record.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getRole() == Role.VIEWER) {
            throw new RuntimeException("Access denied");
        }

        return recordRepository.save(record);
    }

    
    public List<FinancialRecord> getRecords(Long userId) {
        return recordRepository.findByUserId(userId);
    }

    
    public String deleteRecord(Long id) {

        FinancialRecord record = recordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found"));

        User user = userRepository.findById(record.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getRole() == Role.VIEWER) {
            throw new RuntimeException("Access denied");
        }

        recordRepository.deleteById(id);
        return "Record deleted";
    }

    
    public Map<String, Double> getSummary(Long userId) {

        List<FinancialRecord> records = recordRepository.findByUserId(userId);

        double income = 0;
        double expense = 0;

        for (FinancialRecord r : records) {
            if (r.getType().toString().equalsIgnoreCase("INCOME")) {
                income += r.getAmount();
            } else {
                expense += r.getAmount();
            }
        }

        Map<String, Double> summary = new HashMap<>();
        summary.put("totalIncome", income);
        summary.put("totalExpense", expense);
        summary.put("balance", income - expense);

        return summary;
    }
    
    public FinancialRecord updateRecord(Long id, FinancialRecord updatedRecord) {

        FinancialRecord existing = recordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found"));

        User user = userRepository.findById(existing.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getRole() == Role.VIEWER) {
            throw new RuntimeException("Access denied");
        }

        existing.setAmount(updatedRecord.getAmount());
        existing.setType(updatedRecord.getType());
        existing.setCategory(updatedRecord.getCategory());
        existing.setDate(updatedRecord.getDate());

        return recordRepository.save(existing);
    }
}