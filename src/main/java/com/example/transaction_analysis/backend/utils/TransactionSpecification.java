package com.example.transaction_analysis.backend.utils;

import com.example.transaction_analysis.backend.model.NormalizedTransaction;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TransactionSpecification {

    public static Specification<NormalizedTransaction> bankName(String bankName) {
        return (root, query, cb) ->
                bankName == null || bankName.isEmpty()
                        ? null
                        : cb.equal(root.get("bankName"), bankName);
    }

    public static Specification<NormalizedTransaction> narrationContains(String narration) {
        return (root, query, cb) ->
                narration == null || narration.isEmpty()
                        ? null
                        : cb.like(cb.lower(root.get("narration")), "%" + narration.toLowerCase() + "%");
    }

    public static Specification<NormalizedTransaction> narrationListContains(java.util.List<String> keywords) {
        return (root, query, cb) -> {

            if (keywords == null || keywords.isEmpty()) {
                return null;
            }

            java.util.List<jakarta.persistence.criteria.Predicate> orPredicates = new java.util.ArrayList<>();
            for (String key : keywords) {
                if (key != null && !key.trim().isEmpty()) {
                    orPredicates.add(
                            cb.like(
                                    cb.lower(root.get("narration")),
                                    "%" + key.toLowerCase() + "%"
                            )
                    );
                }
            }

            // If all tags were empty strings
            if (orPredicates.isEmpty()) {
                return null;
            }

            return cb.or(orPredicates.toArray(new jakarta.persistence.criteria.Predicate[0]));
        };
    }



    public static Specification<NormalizedTransaction> minAmount(BigDecimal amount) {
        return (root, query, cb) ->
                amount == null
                        ? null
                        : cb.greaterThanOrEqualTo(root.get("amount"), amount);
    }

    public static Specification<NormalizedTransaction> maxAmount(BigDecimal amount) {
        return (root, query, cb) ->
                amount == null
                        ? null
                        : cb.lessThanOrEqualTo(root.get("amount"), amount);
    }

    public static Specification<NormalizedTransaction> startDate(LocalDateTime date) {
        return (root, query, cb) ->
                date == null
                        ? null
                        : cb.greaterThanOrEqualTo(root.get("transactionDate"), date);
    }

    public static Specification<NormalizedTransaction> endDate(LocalDateTime date) {
        return (root, query, cb) ->
                date == null
                        ? null
                        : cb.lessThanOrEqualTo(root.get("transactionDate"), date);
    }

}
