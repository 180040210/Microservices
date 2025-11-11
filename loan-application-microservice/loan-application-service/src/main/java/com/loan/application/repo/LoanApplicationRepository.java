package com.loan.application.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.loan.application.entity.ApplicationStatus;
import com.loan.application.entity.LoanApplication;
@Repository
public interface LoanApplicationRepository extends JpaRepository<LoanApplication, Long>{

	List<LoanApplication> findByStatus(ApplicationStatus status);



	List<LoanApplication> findByLoanPurpose(String loanPurpose);

}
