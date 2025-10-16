package com.loan.transaction.service.service;

import java.time.LocalDateTime;
import java.util.List;

import com.loan.transaction.service.entity.Transaction;

public interface TransactionService {
	public List<Transaction> getAlltransactionsByLoanId(Long loanApplicationId);
	public Transaction saveTransaction(Transaction transaction);
	public void deleteTransaction(Long id);
	public List<Transaction> getByDate(Long LoanApplicationId,LocalDateTime paymentDate,LocalDateTime upToDate);

}
