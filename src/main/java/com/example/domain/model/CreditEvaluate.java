package com.example.domain.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreditEvaluate {
    private String name;
    private String document;
    private double income;
    private double debt;
    private double antique;
    private double credit_history;
    private double amount;

    public CreditEvaluate() {}

    public CreditEvaluate(String name, String document, double income, double debt, double antique, double credit_history, double amount) {
        this.name = name;
        this.document = document;
        this.income = income;
        this.debt = debt;
        this.antique = antique;
        this.credit_history = credit_history;
        this.amount = amount;
    }
    
}
