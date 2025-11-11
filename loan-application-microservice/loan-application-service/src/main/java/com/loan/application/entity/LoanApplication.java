package com.loan.application.entity;

import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.time.LocalDateTime;

@Entity
@EntityListeners(AuditingEntityListener.class)
public class LoanApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Core loan request details
    private Double requestedLoanAmount;
    private Integer requestedTermInYears;
    private String loanPurpose;
    private double outStandingBalence;


    public double getOutStandingBalence() {
		return outStandingBalence;
	}

	public void setOutStandingBalence(double outStandingBalence) {
		this.outStandingBalence = outStandingBalence;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Double getRequestedLoanAmount() {
		return requestedLoanAmount;
	}  

	public void setRequestedLoanAmount(Double requestedLoanAmount) {
		this.requestedLoanAmount = requestedLoanAmount;
	}

	public Integer getRequestedTermInYears() {
		return requestedTermInYears;
	}

	public void setRequestedTermInYears(Integer requestedTermInYears) {
		this.requestedTermInYears = requestedTermInYears;
	}

	public String getLoanPurpose() {
		return loanPurpose;
	}

	public void setLoanPurpose(String loanPurpose) {
		this.loanPurpose = loanPurpose;
	}

	public Applicant getApplicant() {
		return applicant;
	}

	public void setApplicant(Applicant applicant) {
		this.applicant = applicant;
	}

	public ApplicationStatus getStatus() {
		return status;
	}

	public void setStatus(ApplicationStatus status) {
		this.status = status;
	}

	public LocalDateTime getRequestedDate() {
		return requestedDate;
	}

	public void setRequestedDate(LocalDateTime requestedDate) {
		this.requestedDate = requestedDate;
	}

	public LocalDateTime getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(LocalDateTime updatedDate) {
		this.updatedDate = updatedDate;
	}

	// Relationship to the Applicant entity
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "applicant_id", referencedColumnName = "id")
    private Applicant applicant;

    @Enumerated(EnumType.STRING)
    private ApplicationStatus status;

    @CreatedDate
    @Column(name = "requested_date", nullable = false, updatable = false)
    private LocalDateTime requestedDate;

    @LastModifiedDate
    @Column(name = "updated_date")
    private LocalDateTime updatedDate;

}