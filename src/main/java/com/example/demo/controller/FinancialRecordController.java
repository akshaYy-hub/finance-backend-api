package com.example.demo.controller;

import com.example.demo.model.FinancialRecord;
import com.example.demo.service.FinancialRecordService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/records")   
public class FinancialRecordController {

    private final FinancialRecordService recordService;

    public FinancialRecordController(FinancialRecordService recordService) {
        this.recordService = recordService;
    }

    @PostMapping
    public ResponseEntity<?> addRecord(@RequestBody FinancialRecord record) {
        try {
            return ResponseEntity.ok(recordService.addRecord(record));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/{userId}")
    public List<FinancialRecord> getRecords(@PathVariable Long userId) {
        return recordService.getRecords(userId);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteRecord(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(recordService.deleteRecord(id));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateRecord(@PathVariable Long id, @RequestBody FinancialRecord record) {
        try {
            return ResponseEntity.ok(recordService.updateRecord(id, record));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/summary/{userId}")
    public ResponseEntity<?> summary(@PathVariable Long userId) {
        return ResponseEntity.ok(recordService.getSummary(userId));
    }
}