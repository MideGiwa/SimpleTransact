package com.review.simpletransact.dto;

import com.review.simpletransact.utils.TransactionStatus;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class TransactionDto {

    private Long id;

    private BigDecimal amount;

    private String currency;

    private TransactionStatus status;

    private String reference;

    private String description;

    private String paymentMethod;

    private LocalDateTime createdAt;
}
