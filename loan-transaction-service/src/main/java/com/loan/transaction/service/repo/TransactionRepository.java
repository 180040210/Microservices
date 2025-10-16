package com.loan.transaction.service.repo;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.loan.transaction.service.entity.Transaction;
@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
	List<Transaction> findByLoanApplicationId(Long loanApplicationId);
	 List<Transaction> findByLoanApplicationIdAndPaymentDateBetween(
	            Long loanApplicationId,
	            LocalDateTime startDate,
	            LocalDateTime endDate
	    );

}
