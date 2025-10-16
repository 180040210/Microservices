package com.loan.transaction.service.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.loan.transaction.service.client.LoanApplicationClient;
import com.loan.transaction.service.dto.LoanApplicationDto;
import com.loan.transaction.service.entity.Transaction;
import com.loan.transaction.service.repo.TransactionRepository;

import jakarta.persistence.EntityNotFoundException;
@Service
public class TransactionServiceImpl implements TransactionService {
	
	private TransactionRepository repository;
	private LoanApplicationClient applicationClient;
	 public TransactionServiceImpl(TransactionRepository repository, LoanApplicationClient applicationClient) {
		 this.repository=repository;
		 this.applicationClient=applicationClient;
	 }
	@Override
	public List<Transaction> getAlltransactionsByLoanId(Long loanApplicationId) {
		List<Transaction> transaction = repository.findByLoanApplicationId(loanApplicationId);
		LoanApplicationDto getByLoanApplicationById = applicationClient.getLoanApplicationById(loanApplicationId);
		if(getByLoanApplicationById != null) {
			System.out.println("OUTSTANDING BALENCE: " + getByLoanApplicationById.getOutStandingBalence());
		}
		return transaction;
	}

	@Override
	public Transaction saveTransaction(Transaction transaction) {
		LoanApplicationDto getLoanApplicationId = applicationClient.getLoanApplicationById(transaction.getLoanApplicationId());
		double currentBalence = getLoanApplicationId.getOutStandingBalence();
		double newBalence = currentBalence - transaction.getPaymentAmount();
		transaction.setPaymentDate(LocalDateTime.now());
		applicationClient.updateOutStandingBalence(transaction.getLoanApplicationId(), transaction.getPaymentAmount());
		return repository.save(transaction);
	}

	@Override
	public void deleteTransaction(Long id) {
		repository.deleteById(id);
		
	}

	@Override
	public List<Transaction> getByDate(Long loanApplicationId, LocalDateTime paymentDate, LocalDateTime upToDate) {
	    LoanApplicationDto loanApplication = applicationClient.getLoanApplicationById(loanApplicationId);

	    if (loanApplication == null) {
	        throw new EntityNotFoundException("LoanApplication not found for id: " + loanApplicationId);
	    }

	    return repository.findByLoanApplicationIdAndPaymentDateBetween(
	            loanApplication.getLoanApplicationId(), paymentDate, upToDate);
	}



}
