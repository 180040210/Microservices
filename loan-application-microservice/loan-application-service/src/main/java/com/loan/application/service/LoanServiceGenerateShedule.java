package com.loan.application.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.Comment;
import org.springframework.stereotype.Component;

import com.loan.application.dto.InstallmentEntry;
import com.loan.application.dto.InstallmentSchedule;
import com.loan.application.entity.LoanApplication;
@Component
public class LoanServiceGenerateShedule {

	private static final double FIXED_ANNUAL_INTEREST_RATE = 0.05; // 5%

    public InstallmentSchedule generateSchedule(LoanApplication application) {
        double loanAmount = application.getRequestedLoanAmount();
        int termInYears = application.getRequestedTermInYears();
        int totalPayments = termInYears * 12;

        double monthlyInterestRate = FIXED_ANNUAL_INTEREST_RATE / 12;
        double monthlyPayment = calculateMonthlyPayment(loanAmount, monthlyInterestRate, totalPayments);

        double remainingBalance = loanAmount;
        List<InstallmentEntry> scheduleEntries = new ArrayList<>();
        LocalDate paymentDate = LocalDate.now().plusMonths(1);

        for (int i = 1; i <= totalPayments; i++) {
            double interestForMonth = remainingBalance * monthlyInterestRate;
            double principalForMonth = monthlyPayment - interestForMonth;

            remainingBalance = remainingBalance - principalForMonth;
            
            if (remainingBalance < 0) {
                principalForMonth += remainingBalance;
                remainingBalance = 0;
            }

            scheduleEntries.add(new InstallmentEntry(
                i,
                paymentDate,
                round(monthlyPayment),
                round(principalForMonth),
                round(interestForMonth),
                round(remainingBalance)
            ));
            paymentDate = paymentDate.plusMonths(1);
        }

        return new InstallmentSchedule(scheduleEntries);
    }

    private double calculateMonthlyPayment(double loanAmount, double monthlyInterestRate, int totalPayments) {
        if (monthlyInterestRate == 0) {
            return loanAmount / totalPayments;
        }
        
        double numerator = loanAmount * monthlyInterestRate;
        double denominator = 1 - Math.pow(1 + monthlyInterestRate, -totalPayments);
        return round(numerator / denominator);
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
