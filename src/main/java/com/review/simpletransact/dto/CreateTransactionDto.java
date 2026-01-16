package com.review.simpletransact.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CreateTransactionDto {

    @NotNull
    @Positive
    private BigDecimal amount;

    @NotNull
    private String currency;

    private String description;

    @NotNull
    private String paymentMethod;
}
