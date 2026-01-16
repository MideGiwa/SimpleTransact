package com.review.simpletransact.model;

import com.review.simpletransact.utils.TransactionStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
@Data
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private BigDecimal amount;

    @NotNull
    private String currency;

    private String description;

    @NotNull
    private String paymentMethod;

    @NotNull
    @Enumerated(EnumType.STRING)
    private TransactionStatus status;

    @Column(unique = true)
    private String reference;

    private LocalDateTime createdAt = LocalDateTime.now();

   
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;


}
