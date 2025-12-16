package com.example.transaction_analysis.backend.services;

import com.example.transaction_analysis.backend.dto.TransactionFilterRequest;
import com.example.transaction_analysis.backend.model.NormalizedTransaction;
import com.example.transaction_analysis.backend.repository.NormalizedTransactionRepository;
import com.example.transaction_analysis.backend.utils.TransactionSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final NormalizedTransactionRepository repo;

    public List<NormalizedTransaction> filterTransactions(TransactionFilterRequest filter) {

        Specification<NormalizedTransaction> spec = Specification.where((root, query, cb) -> cb.conjunction());


        if (filter.getBankName() != null && !filter.getBankName().isEmpty()) {
            spec = spec.and(TransactionSpecification.bankName(filter.getBankName()));
        }
        if (filter.getNarration() != null && !filter.getNarration().isEmpty()) {
            spec = spec.and(TransactionSpecification.narrationContains(filter.getNarration()));
        }
        if (filter.getNarrationList() != null && !filter.getNarrationList().isEmpty()) {
            spec = spec.and(TransactionSpecification.narrationListContains(filter.getNarrationList()));
        }
        if (filter.getMinAmount() != null) {
            spec = spec.and(TransactionSpecification.minAmount(BigDecimal.valueOf(filter.getMinAmount())));
        }
        if (filter.getMaxAmount() != null) {
            spec = spec.and(TransactionSpecification.maxAmount(BigDecimal.valueOf(filter.getMaxAmount())));
        }
        if (filter.getStartDate() != null) {
            spec = spec.and(TransactionSpecification.startDate(filter.getStartDate()));
        }
        if (filter.getEndDate() != null) {
            spec = spec.and(TransactionSpecification.endDate(filter.getEndDate()));
        }

        return repo.findAll(spec);
    }

}
