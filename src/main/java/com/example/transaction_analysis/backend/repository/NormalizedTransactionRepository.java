package com.example.transaction_analysis.backend.repository;

import com.example.transaction_analysis.backend.model.NormalizedTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface NormalizedTransactionRepository
        extends JpaRepository<NormalizedTransaction, Long>,
        JpaSpecificationExecutor<NormalizedTransaction> {
}