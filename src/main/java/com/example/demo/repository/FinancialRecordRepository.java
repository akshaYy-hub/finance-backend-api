package com.example.demo.repository;

import com.example.demo.model.FinancialRecord;
import com.example.demo.model.RecordType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FinancialRecordRepository extends JpaRepository<FinancialRecord, Long> {

   
    List<FinancialRecord> findByUserId(Long userId);

   
    List<FinancialRecord> findByUserIdAndType(Long userId, RecordType type);
}