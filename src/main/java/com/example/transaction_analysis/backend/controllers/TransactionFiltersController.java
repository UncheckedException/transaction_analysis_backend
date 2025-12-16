package com.example.transaction_analysis.backend.controllers;

import com.example.transaction_analysis.backend.dto.TransactionFilterRequest;
import com.example.transaction_analysis.backend.model.NormalizedTransaction;
import com.example.transaction_analysis.backend.services.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionFiltersController {

    private final TransactionService transactionService;

    // 1️⃣ Filter by any combination
    @PostMapping("/filter")
    public List<NormalizedTransaction> filter(@RequestBody TransactionFilterRequest filter) {
        return transactionService.filterTransactions(filter);
    }

    // 2️⃣ Filter by bank
    @GetMapping("/bank/{bankName}")
    public List<NormalizedTransaction> byBank(@PathVariable String bankName) {
        TransactionFilterRequest req = new TransactionFilterRequest();
        req.setBankName(bankName);
        return transactionService.filterTransactions(req);
    }

    // 3️⃣ Filter by Date Range
    @GetMapping("/date-range")
    public List<NormalizedTransaction> byDateRange(
            @RequestParam String start,
            @RequestParam String end) {

        TransactionFilterRequest req = new TransactionFilterRequest();
        req.setStartDate(java.time.LocalDateTime.parse(start));
        req.setEndDate(java.time.LocalDateTime.parse(end));

        return transactionService.filterTransactions(req);
    }

    // 4️⃣ Filter by Amount Range
    @GetMapping("/amount-range")
    public List<NormalizedTransaction> byAmountRange(
            @RequestParam Double min,
            @RequestParam Double max) {

        TransactionFilterRequest req = new TransactionFilterRequest();
        req.setMinAmount(min);
        req.setMaxAmount(max);

        return transactionService.filterTransactions(req);
    }

    // 5️⃣ Search Narration
    @GetMapping("/search")
    public List<NormalizedTransaction> search(@RequestParam String q) {
        TransactionFilterRequest req = new TransactionFilterRequest();
        req.setNarration(q);
        return transactionService.filterTransactions(req);
    }
}
