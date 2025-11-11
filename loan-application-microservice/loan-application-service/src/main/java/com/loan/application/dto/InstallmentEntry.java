package com.loan.application.dto;

import java.time.LocalDate;

public class InstallmentEntry {

    private int installmentNumber;
    private LocalDate paymentDate;
    private double monthlyPayment;
    private double principalPaid;
    private double interestPaid;
    private double remainingBalance;

    public InstallmentEntry() {
    }

    public InstallmentEntry(int installmentNumber, LocalDate paymentDate, double monthlyPayment, double principalPaid, double interestPaid, double remainingBalance) {
        this.installmentNumber = installmentNumber;
        this.paymentDate = paymentDate;
        this.monthlyPayment = monthlyPayment;
        this.principalPaid = principalPaid;
        this.interestPaid = interestPaid;
        this.remainingBalance = remainingBalance;
    }

    public int getInstallmentNumber() {
        return installmentNumber;
    }

    public void setInstallmentNumber(int installmentNumber) {
        this.installmentNumber = installmentNumber;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    public double getMonthlyPayment() {
        return monthlyPayment;
    }

    public void setMonthlyPayment(double monthlyPayment) {
        this.monthlyPayment = monthlyPayment;
    }

    public double getPrincipalPaid() {
        return principalPaid;
    }

    public void setPrincipalPaid(double principalPaid) {
        this.principalPaid = principalPaid;
    }

    public double getInterestPaid() {
        return interestPaid;
    }

    public void setInterestPaid(double interestPaid) {
        this.interestPaid = interestPaid;
    }

    public double getRemainingBalance() {
        return remainingBalance;
    }

    public void setRemainingBalance(double remainingBalance) {
        this.remainingBalance = remainingBalance;
    }
}