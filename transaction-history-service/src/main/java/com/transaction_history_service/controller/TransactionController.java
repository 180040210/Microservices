package com.transaction_history_service.controller;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.transaction_history_service.entity.Transaction;
import com.transaction_history_service.service.TransactionService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }
    public static final String CIRCUIT_BREAKER = "CircuitBreaker";

    @PostMapping
    @CircuitBreaker(name = CIRCUIT_BREAKER,fallbackMethod = "fallBackMethod")
    public ResponseEntity<Transaction> createTransaction(
                                                         @RequestBody Transaction transaction) {
        Transaction savedTransaction = transactionService.saveTransaction(transaction);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedTransaction);
    }
    
    public ResponseEntity<String> fallBackMethod(Transaction transaction, Exception throwable) {
        String fallBackMessage = "Fallback triggered while creating transaction. Reason: " 
                                 + throwable.getMessage();
        return ResponseEntity.ok(fallBackMessage);
    }
    int count =1;

    @GetMapping("/card/{cardId}")
    @Retry(name = CIRCUIT_BREAKER , fallbackMethod = "fallBackMethodForGetTransactionByCard")
    public ResponseEntity<List<Transaction>> getTransactionsByCard(@PathVariable Long cardId) {
    	System.out.println("this method called and the count is"+count++);
        List<Transaction> transactions = transactionService.getTransactionsForCard(cardId);
        
        return ResponseEntity.ok(transactions);
    }
    public ResponseEntity<List<Transaction>> fallBackMethodForGetTransactionByCard(Long cardId, Throwable throwable) {
        String errorMessage = "Fallback triggered while fetching transactions for card ID: "
                              + cardId + ". Reason: " + throwable.getMessage();

        // You can return an empty list or a default response
        List<Transaction> emptyList = Collections.emptyList();
        return ResponseEntity.ok(emptyList);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTransaction(@PathVariable Long id) {
        transactionService.deleteTransaction(id);
        return ResponseEntity.ok("Transaction with ID " + id + " deleted successfully.");
    }
//    @GetMapping("/between-dates")
//    public ResponseEntity<List<Transaction>> getTransactionsBetweenDates(
//            @RequestParam("startDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
//            @RequestParam("endDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
//        List<Transaction> transactions = transactionService.getTransactionsBetweenDates(startDate, endDate);
//        return ResponseEntity.ok(transactions);
//    }

}
