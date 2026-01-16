package com.review.simpletransact.mapper;

import com.review.simpletransact.dto.TransactionDto;
import com.review.simpletransact.model.Transaction;

public class TransactionMapper {

    public static TransactionDto toDto(Transaction transaction) {
        TransactionDto dto = new TransactionDto();
        dto.setId(transaction.getId());
        dto.setAmount(transaction.getAmount());
        dto.setCurrency(transaction.getCurrency());
        dto.setStatus(transaction.getStatus());
        dto.setReference(transaction.getReference());
        dto.setDescription(transaction.getDescription());
        dto.setPaymentMethod(transaction.getPaymentMethod());
        dto.setCreatedAt(transaction.getCreatedAt());
        return dto;
    }
}
