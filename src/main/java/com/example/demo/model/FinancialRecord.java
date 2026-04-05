package com.example.demo.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "records")
public class FinancialRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double amount;

    private String type;

    private String category;

    private LocalDate date;

    private Long userId;

    public FinancialRecord() {}

    public FinancialRecord(double amount, String type, String category, LocalDate date, Long userId) {
        this.amount = amount;
        this.type = type;
        this.category = category;
        this.date = date;
        this.userId = userId;
    }

    
    public Long getId() { return id; }
    public double getAmount() { return amount; }
    public String getType() { return type; }
    public String getCategory() { return category; }
    public LocalDate getDate() { return date; }
    public Long getUserId() { return userId; }

    
    public void setId(Long id) { this.id = id; }
    public void setAmount(double amount) { this.amount = amount; }
    public void setType(String type) { this.type = type; }
    public void setCategory(String category) { this.category = category; }
    public void setDate(LocalDate date) { this.date = date; }
    public void setUserId(Long userId) { this.userId = userId; }
}