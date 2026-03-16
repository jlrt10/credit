package com.example.api.controller;

import com.example.api.dto.CreditEvaluateDTO;
import com.example.application.service.CreditEvaluateServices;
import com.example.domain.model.CreditEvaluate;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/credit")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CreditController {
    @Inject
    CreditEvaluateServices creditEvaluateServices;

    @POST
    public Response CreditEvaluate(@Valid CreditEvaluateDTO creditEvaluateDTO) {
        CreditEvaluate creditEvaluate = new CreditEvaluate(
            creditEvaluateDTO.name, 
            creditEvaluateDTO.document, 
            creditEvaluateDTO.income, 
            creditEvaluateDTO.debt, 
            creditEvaluateDTO.antique, 
            creditEvaluateDTO.credit_history, 
            creditEvaluateDTO.amount);
        CreditEvaluate creditEvaluateResponse = creditEvaluateServices.creditEvaluate(creditEvaluate);
        return Response.status(Response.Status.OK)
                .entity(creditEvaluateResponse)
                .build();
    }
    
}
