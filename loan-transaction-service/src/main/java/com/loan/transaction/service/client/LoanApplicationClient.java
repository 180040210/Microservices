package com.loan.transaction.service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.loan.transaction.service.dto.LoanApplicationDto;

@FeignClient(name = "loan-application-service", url = "http://localhost:8084")
public interface LoanApplicationClient {
	
	@GetMapping("/api/loans/{id}")
	LoanApplicationDto getLoanApplicationById(@PathVariable("id") Long loanApplicationId );
	@PutMapping("/api/loans/{id}/pay")
	LoanApplicationDto updateOutStandingBalence(@PathVariable Long id, @RequestParam double paymentAmount );

}
