package com.example.api.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class CreditEvaluateDTO {
    public String name;
    @NotNull(message = "El numero de documento es requerido")
    public String document;
    @NotNull(message = "El ingreso mensual es requerido")
    public double income;
    @NotNull(message = "La deuda es requerida")
    public double debt;
    @NotNull(message = "La antiguedad laboral es requerida")
    public double antique;
    @NotNull(message = "La antiguedad laboral es requerida")
    public double credit_history;
    @NotNull(message = "El monto es requerido")
    @Positive(message = "El monto debe ser mayor que 0")
    public double amount;
}
