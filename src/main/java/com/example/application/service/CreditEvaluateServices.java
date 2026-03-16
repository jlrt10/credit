package com.example.application.service;

import com.example.domain.model.CreditEvaluate;
import com.example.domain.port.CreditEvaluateRepositoryPort;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CreditEvaluateServices {
    @Inject
    CreditEvaluateRepositoryPort creditEvaluateRepositoryPort;

    public CreditEvaluate creditEvaluate(CreditEvaluate creditEvaluate){
        return creditEvaluateRepositoryPort.creditEvaluate(creditEvaluate);

    } 
}
