package com.loan.application.service;

import com.loan.application.dto.InstallmentSchedule;
import com.loan.application.entity.Applicant;
import com.loan.application.entity.ApplicationStatus;
import com.loan.application.entity.LoanApplication;
import com.loan.application.exception.ApplicationNotFoundException;
import com.loan.application.repo.LoanApplicationRepository;

import lombok.extern.slf4j.Slf4j;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Slf4j
@Service
public class LoanApplicationServiceImpl implements LoanApplicationService {

    @Autowired
    private LoanApplicationRepository loanApplicationRepository;
    @Autowired
    private LoanServiceGenerateShedule loanService;
    
    private static final double MIN_ANNUAL_INCOME_FOR_AUTO_APPROVAL = 80000.00;
    private static final int MIN_AGE_FOR_AUTO_APPROVAL = 30;
    private static final double MAX_ANNUAL_INCOME_FOR_AUTO_REJECTION = 20000.00;
    private static final int MAX_AGE_FOR_AUTO_REJECTION = 21;
    
    private static final Logger logger = LoggerFactory.getLogger(LoanApplicationServiceImpl.class);

    @Transactional
    public LoanApplication submitApplication(LoanApplication application) {
        Applicant applicant = application.getApplicant();

        if (applicant != null) {
            // 1. Check for AUTO REJECTION
            if (applicant.getAnnualIncome() < MAX_ANNUAL_INCOME_FOR_AUTO_REJECTION &&
                applicant.getAge() < MAX_AGE_FOR_AUTO_REJECTION) {
                application.setStatus(ApplicationStatus.REJECTED);
            } 
            // 2. Check for AUTO APPROVAL
            else if (applicant.getAnnualIncome() >= MIN_ANNUAL_INCOME_FOR_AUTO_APPROVAL &&
                       applicant.getAge() >= MIN_AGE_FOR_AUTO_APPROVAL) {
                application.setStatus(ApplicationStatus.APPROVED);
                application.setOutStandingBalence(application.getRequestedLoanAmount());
            } 
            // 3. DEFAULT: If neither above, set to UNDER_REVIEW
            else {
                application.setStatus(ApplicationStatus.UNDER_REVIEW);
            }
        } else {
            // If there's no applicant data, set to UNDER_REVIEW as a safe default
            application.setStatus(ApplicationStatus.UNDER_REVIEW);
        }
        
        // NOTE: You still need the bidirectional fix from previous turns!
        // If you haven't fixed the NullPointerException yet, you must add:
        // if (applicant != null) { applicant.setLoanApplication(application); }
        logger.info("this is submit application inside loanapplicationserviceimpl");
        return loanApplicationRepository.save(application);
    }
    public LoanApplication getApplicationById(Long applicationId) {
        logger.info("this is get application by loan id inside loanapplicationserviceimpl");

        return loanApplicationRepository.findById(applicationId)
                .orElseThrow(() -> new ApplicationNotFoundException("Loan application not found with ID: " + applicationId));
    }

    public List<LoanApplication> getApplicationsByStatus(ApplicationStatus status) {
        logger.info("this is get application by status inside loanapplicationserviceimpl");

        return loanApplicationRepository.findByStatus(status);
    }
    
    public List<LoanApplication> getApplicationsByLoanType(String loanPurpose) {
        logger.info("this is get application by loan type inside loanapplicationserviceimpl");

        return loanApplicationRepository.findByLoanPurpose(loanPurpose);
    }

    @Transactional
    public LoanApplication updateApplication(Long applicationId, LoanApplication updatedApplication) {
        LoanApplication existingApplication = loanApplicationRepository.findById(applicationId)
                .orElseThrow(() -> new ApplicationNotFoundException("Loan application not found with ID: " + applicationId));

        existingApplication.setRequestedLoanAmount(updatedApplication.getRequestedLoanAmount());
        existingApplication.setRequestedTermInYears(updatedApplication.getRequestedTermInYears());
        existingApplication.setLoanPurpose(updatedApplication.getLoanPurpose());
        
        existingApplication.getApplicant().setFirstName(updatedApplication.getApplicant().getFirstName());
        existingApplication.getApplicant().setLastName(updatedApplication.getApplicant().getLastName());
        existingApplication.getApplicant().setEmail(updatedApplication.getApplicant().getEmail());
        existingApplication.getApplicant().setPhoneNumber(updatedApplication.getApplicant().getPhoneNumber());
        existingApplication.getApplicant().setSsn(updatedApplication.getApplicant().getSsn());
        existingApplication.getApplicant().setAnnualIncome(updatedApplication.getApplicant().getAnnualIncome());
        existingApplication.getApplicant().setMonthlyDebtPayments(updatedApplication.getApplicant().getMonthlyDebtPayments());
        existingApplication.getApplicant().setAge(updatedApplication.getApplicant().getAge());

        return loanApplicationRepository.save(existingApplication);
    }

    @Transactional
    public void deleteApplication(Long applicationId) {
        if (!loanApplicationRepository.existsById(applicationId)) {
            throw new ApplicationNotFoundException("Loan application not found with ID: " + applicationId);
        }
        loanApplicationRepository.deleteById(applicationId);
    }

    @Transactional
    public LoanApplication updateOutstandingBalance(Long applicationId, double paymentAmount) {
        LoanApplication application = getApplicationById(applicationId);
        
        double currentBalance = application.getOutStandingBalence();
        if (currentBalance < paymentAmount) {
            throw new IllegalArgumentException("Payment amount exceeds outstanding balance.");
        }
        
        application.setOutStandingBalence(currentBalance - paymentAmount);
        return loanApplicationRepository.save(application);
    }

    public InstallmentSchedule getInstallmentSchedule(Long applicationId) {
        LoanApplication application = getApplicationById(applicationId);
        if (application.getStatus() != ApplicationStatus.APPROVED) {
            throw new IllegalStateException("Cannot generate a schedule for a loan that is not approved.");
        }
        return loanService.generateSchedule(application);
    }
}