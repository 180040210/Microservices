package com.loan.transaction.service.controller;

import com.loan.transaction.service.entity.Transaction;
import com.loan.transaction.service.service.TransactionService;
import com.loan.transaction.service.service.TransactionServiceImpl;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionServiceImpl transactionService;

    public TransactionController(TransactionServiceImpl transactionService) {
        this.transactionService = transactionService;
    }

    // ✅ Create a new transaction
    @PostMapping
    public ResponseEntity<Transaction> createTransaction(@RequestBody Transaction transaction) {
        Transaction savedTransaction = transactionService.saveTransaction(transaction);
        return new ResponseEntity<>(savedTransaction, HttpStatus.CREATED);
    }

    // ✅ Get all transactions for a loan application
    @GetMapping("/loan/{loanId}")
    public ResponseEntity<List<Transaction>> getTransactionsByLoanId(@PathVariable("loanId") Long loanId) {
        List<Transaction> transactions = transactionService.getAlltransactionsByLoanId(loanId);
        return ResponseEntity.ok(transactions);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTransaction(@PathVariable Long id) {
        transactionService.deleteTransaction(id);
        return ResponseEntity.ok("Transaction with ID " + id + " deleted successfully.");
    }


    @GetMapping("/by-date")
    public ResponseEntity<List<Transaction>> getTransactionsByDate(
            @RequestParam Long loanApplicationId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime paymentDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime upToDate) {

        List<Transaction> transactions = transactionService.getByDate(loanApplicationId, paymentDate, upToDate);

        if (transactions.isEmpty()) {
            return ResponseEntity.noContent().build(); 
        }

        return ResponseEntity.ok(transactions);
    }
}
