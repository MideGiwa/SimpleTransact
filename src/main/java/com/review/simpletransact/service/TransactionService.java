package com.review.simpletransact.service;

import com.review.simpletransact.dto.CreateTransactionDto;
import com.review.simpletransact.mapper.TransactionMapper;
import com.review.simpletransact.model.Transaction;
import com.review.simpletransact.utils.TransactionStatus;
import com.review.simpletransact.model.User;
import com.review.simpletransact.repository.TransactionRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class TransactionService {

    private final TransactionRepository transactionRepository;

    // Create a new transaction for a user
    public Transaction createTransaction(User user, CreateTransactionDto dto) {
        Transaction transaction = new Transaction();
        transaction.setUser(user);
        transaction.setAmount(dto.getAmount());
        transaction.setCurrency(dto.getCurrency());
        transaction.setDescription(dto.getDescription());
        transaction.setPaymentMethod(dto.getPaymentMethod());
        transaction.setStatus(TransactionStatus.PENDING);
        transaction.setReference("TXN-" + System.currentTimeMillis());

        return transactionRepository.save(transaction);
    }

    // Get all transactions for a user
    public List<Transaction> getUserTransactions(User user) {
        return user.getTransactions();
    }

    // Get a single transaction by reference
    public Transaction getTransactionByReference(User user, String reference) {
        return user.getTransactions()
                .stream()
                .filter(t -> t.getReference().equals(reference))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Transaction not found"));
    }

    // Update transaction status
    public Transaction updateStatus(Transaction transaction, TransactionStatus status) {
        transaction.setStatus(status);
        return transactionRepository.save(transaction);
    }

    // Map to DTO
    public List<com.review.simpletransact.dto.TransactionDto> getUserTransactionsDto(User user) {
        return getUserTransactions(user)
                .stream()
                .map(TransactionMapper::toDto)
                .collect(Collectors.toList());
    }
}
