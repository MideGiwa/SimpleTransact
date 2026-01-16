package com.review.simpletransact.controller;

import com.review.simpletransact.dto.CreateTransactionDto;
import com.review.simpletransact.dto.TransactionDto;
import com.review.simpletransact.mapper.TransactionMapper;
import com.review.simpletransact.model.Transaction;
import com.review.simpletransact.model.User;
import com.review.simpletransact.service.TransactionService;
import com.review.simpletransact.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionsController {

    private final UserService userService;
    private final TransactionService transactionService;

    // ---------------- CREATE TRANSACTION ----------------
    @PostMapping
    public TransactionDto createTransaction(
            @Valid @RequestBody CreateTransactionDto createDto,
            Authentication authentication
    ) {
        String email = authentication.getName();

        User user = userService.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Transaction transaction = transactionService.createTransaction(user, createDto);

        return TransactionMapper.toDto(transaction);
    }

    // ---------------- GET ALL TRANSACTIONS ----------------
    @GetMapping
    public List<TransactionDto> getUserTransactions(Authentication authentication) {
        String email = authentication.getName();
        User user = userService.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return transactionService.getUserTransactionsDto(user);
    }

    // ---------------- GET TRANSACTION BY REFERENCE ----------------
    @GetMapping("/{reference}")
    public TransactionDto getTransactionByReference(
            @PathVariable String reference,
            Authentication authentication
    ) {
        String email = authentication.getName();
        User user = userService.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Transaction transaction = transactionService.getTransactionByReference(user, reference);

        return TransactionMapper.toDto(transaction);
    }
}
