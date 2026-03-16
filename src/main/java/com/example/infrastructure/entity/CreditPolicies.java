package com.example.infrastructure.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "credit_policies")
public class CreditPolicies {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    public String risk_level;
    public Integer min_score;
    public Integer max_score;
    public Float base_rate;
    public Float max_amount_factor;
    public Integer max_term_months;
    public Boolean active = true;
}
