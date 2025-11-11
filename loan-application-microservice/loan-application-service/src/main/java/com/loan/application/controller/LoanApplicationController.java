package com.loan.application.controller;



import com.loan.application.dto.InstallmentSchedule;
import com.loan.application.entity.ApplicationStatus;
import com.loan.application.entity.LoanApplication;
import com.loan.application.service.LoanApplicationService;
import com.loan.application.service.LoanApplicationServiceImpl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class LoanApplicationController {

    @Autowired
    private LoanApplicationServiceImpl loanApplicationService;
    private static final Logger logger = LoggerFactory.getLogger(LoanApplicationController.class);

    @PostMapping("/apply")
    public ResponseEntity<LoanApplication> submitLoanApplication(@RequestBody LoanApplication application) {
        LoanApplication newApplication = loanApplicationService.submitApplication(application);
        return new ResponseEntity<>(newApplication, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LoanApplication> getApplicationById(@PathVariable Long id) {
        LoanApplication application = loanApplicationService.getApplicationById(id);
        logger.info("this comes from get application by id inside loan application controller");
        return new ResponseEntity<>(application, HttpStatus.OK);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<LoanApplication>> getApplicationsByStatus(@PathVariable ApplicationStatus status) {
        List<LoanApplication> applications = loanApplicationService.getApplicationsByStatus(status);
        return new ResponseEntity<>(applications, HttpStatus.OK);
    }

    @GetMapping("/type/{purpose}")
    public ResponseEntity<List<LoanApplication>> getApplicationsByLoanType(@PathVariable String purpose) {
        List<LoanApplication> applications = loanApplicationService.getApplicationsByLoanType(purpose);
        return new ResponseEntity<>(applications, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LoanApplication> updateLoanApplication(@PathVariable Long id, @RequestBody LoanApplication updatedApplication) {
        LoanApplication application = loanApplicationService.updateApplication(id, updatedApplication);
        return new ResponseEntity<>(application, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLoanApplication(@PathVariable Long id) {
        loanApplicationService.deleteApplication(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/{id}/pay")
    public ResponseEntity<LoanApplication> makePayment(@PathVariable Long id, @RequestParam double paymentAmount) {
        LoanApplication application = loanApplicationService.updateOutstandingBalance(id, paymentAmount);
        return new ResponseEntity<>(application, HttpStatus.OK);
    }

    @GetMapping("/{id}/schedule")
    public ResponseEntity<InstallmentSchedule> getPaymentSchedule(@PathVariable Long id) {
        InstallmentSchedule schedule = loanApplicationService.getInstallmentSchedule(id);
        return new ResponseEntity<>(schedule, HttpStatus.OK);
    }
}
