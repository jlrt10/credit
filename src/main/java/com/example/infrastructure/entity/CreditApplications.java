package com.example.infrastructure.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "credit_applications")
public class CreditApplications {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    @CreationTimestamp
    public LocalDateTime created_at;
    @UpdateTimestamp 
    public LocalDateTime updated_at;
    public String client_id;
    public String client_name;
    public Float monthly_income;
    public Float requested_amount;
    public Integer term_months;
    public Integer credit_score;
    public Float assigned_rate;
    public String status = "PENDING";
    public String risk_level;
}
