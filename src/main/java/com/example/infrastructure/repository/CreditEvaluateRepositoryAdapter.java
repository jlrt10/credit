package com.example.infrastructure.repository;

import com.example.domain.model.CreditEvaluate;
import com.example.domain.port.CreditEvaluateRepositoryPort;
import com.example.infrastructure.entity.CreditPolicies;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class CreditEvaluateRepositoryAdapter implements CreditEvaluateRepositoryPort {

    @Override
    public CreditEvaluate creditEvaluate(CreditEvaluate creditEvaluate) {
        CreditPolicies creditPolicies = new CreditPolicies();
        return creditEvaluate;
    }
    
}
