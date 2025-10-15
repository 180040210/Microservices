package com.transaction_history_service.service;

import java.time.LocalDateTime;
import java.util.List;

import com.transaction_history_service.entity.Transaction;

public interface TransactionService {
	 public Transaction saveTransaction(Transaction transaction) ;
	    public List<Transaction> getTransactionsForCard(Long cardApplicationId) ;
	    public void deleteTransaction(Long id);
	    //public List<Transaction> getTransactionsBetweenDates(LocalDateTime startDate, LocalDateTime endDate);


}
