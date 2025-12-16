package com.example.transaction_analysis.backend.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.sql.Timestamp;

@Entity
@Table(name = "normalized_transactions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NormalizedTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String bankName;

    private Timestamp transactionDate;

    @Column(columnDefinition = "TEXT")
    private String narration;

    private BigDecimal amount;

    private String type;

    private String category;

    private String referenceNumber;

    @CreationTimestamp
    private Timestamp createdAt;
}


