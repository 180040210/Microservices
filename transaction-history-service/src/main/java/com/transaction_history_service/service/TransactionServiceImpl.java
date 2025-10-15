package com.transaction_history_service.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.transaction_history_service.client.CardApplicationClient;
import com.transaction_history_service.dto.CardApplication;
import com.transaction_history_service.entity.Transaction;
import com.transaction_history_service.repository.TransactionRepository;

@Service
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final CardApplicationClient cardApplicationClient;

    public TransactionServiceImpl(TransactionRepository transactionRepository,
                                  CardApplicationClient cardApplicationClient) {
        this.transactionRepository = transactionRepository;
        this.cardApplicationClient = cardApplicationClient;
    }

    @Override
    @Transactional
    public Transaction saveTransaction(Transaction transaction) {
        transaction.setDateAndTime(LocalDateTime.now());

        // Fetch card application details from CardApplication Service
        CardApplication cardApp = cardApplicationClient.getCardApplication(transaction.getCardApplicationId());
        if (cardApp == null) {
            throw new RuntimeException("Card application with ID " + transaction.getCardApplicationId() + " not found");
        }

        double currentBalance = cardApp.getAvailableBalance();

        // Validate available balance
        if (currentBalance < transaction.getAmount()) {
            throw new RuntimeException("Insufficient balance! Available: " + currentBalance);
        }

        // Deduct transaction amount
        double newBalance = currentBalance - transaction.getAmount();

     // Deduct transaction amount
        cardApplicationClient.updateAvailableBalance(cardApp.getId(), transaction.getAmount(), true);


        // Save transaction in local DB
        return transactionRepository.save(transaction);
    }

    @Override
    public List<Transaction> getTransactionsForCard(Long cardApplicationId) {
        List<Transaction> transactions = transactionRepository.findByCardApplicationId(cardApplicationId);

        // Debug/logging: fetch latest balance from CardApplication service
        CardApplication cardApp = cardApplicationClient.getCardApplication(cardApplicationId);
        if (cardApp != null) {
            System.out.println("Card " + cardApp.getCardType() +
                               " | Available Balance: " + cardApp.getAvailableBalance());
        }

        return transactions;
    }

    @Override
    @Transactional
    public void deleteTransaction(Long id) {
        if (!transactionRepository.existsById(id)) {
            throw new RuntimeException("Transaction with ID " + id + " not found");
        }
        transactionRepository.deleteById(id);
    }
//    @Override
//    public List<Transaction> getTransactionsBetweenDates(LocalDateTime startDate, LocalDateTime endDate) {
//        return transactionRepository.findTransactionsBetween(startDate, endDate);
//    }

}
