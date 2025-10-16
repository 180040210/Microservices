package com.loan.transaction.service.dto;

import java.time.LocalDateTime;

public class LoanApplicationDto {
	public double getRequestedLoanAmount() {
		return requestedLoanAmount;
	}
	public void setRequestedLoanAmount(double requestedLoanAmount) {
		this.requestedLoanAmount = requestedLoanAmount;
	}
	private long loanApplicationId;
	private double requestedLoanAmount;
	private double outStandingBalence;
	private LocalDateTime updatedDate;

	public long getLoanApplicationId() {
		return loanApplicationId;
	}
	public void setLoanApplicationId(long loanApplicationId) {
		this.loanApplicationId = loanApplicationId;
	}
	public double getOutStandingBalence() {
		return outStandingBalence;
	}
	public void setOutStandingBalence(double outStandingBalence) {
		this.outStandingBalence = outStandingBalence;
	}
	public LocalDateTime getUpdatedDate() {
		return updatedDate;
	}
	public void setUpdatedDate(LocalDateTime updatedDate) {
		this.updatedDate = updatedDate;
	}

}
