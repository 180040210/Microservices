package com.card.management.service;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.card.management.entity.ApplicationStatus;
import com.card.management.entity.CardApplication;
import com.card.management.exceptions.ApplicationNotFound;
import com.card.management.exceptions.CustomExceptions;
import com.card.management.repository.CardApplicationRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Transactional
public class CardApplicationServiceImpl implements CardApplicationService {

    private final CardApplicationRepository cardApplicationRepository;

    public CardApplicationServiceImpl(CardApplicationRepository cardApplicationRepository) {
        this.cardApplicationRepository = cardApplicationRepository;
    }

    @Override
    public CardApplication createCardApplication(CardApplication cardApplication) {
        cardApplication.setApplicationDate(LocalDate.now());
        boolean eligible = isEligible(cardApplication);
        if (eligible) {
            cardApplication.setStatus(ApplicationStatus.APPROVED);
            double limit = calculateLimit(cardApplication.getCustomer().getAnnualIncome());
            cardApplication.setCreditLimit(limit);
            cardApplication.setAvailableBalance(limit);
        } else if (cardApplication.getCustomer().getAnnualIncome() < 30000) {
            cardApplication.setStatus(ApplicationStatus.UNDER_REVIEW);
        } else {
            cardApplication.setStatus(ApplicationStatus.REJECTED);
        }
        
        return cardApplicationRepository.save(cardApplication);
    }

    @Override
    public CardApplication getBYId(Long id) {
        return cardApplicationRepository.findById(id)
                .orElseThrow(() -> new ApplicationNotFound("Application with ID " + id + " not found"));
    }

    @Override
    public boolean isEligible(CardApplication cardApplication) {
        if (cardApplication.getCustomer().getAge() < 18) {
            return false;
        }
        int simulatedCreditScore = 700;
        return simulatedCreditScore >= 650;
    }

    @Override
    public CardApplication updateStatus(Long id, ApplicationStatus newStatus) {
        CardApplication application = cardApplicationRepository.findById(id)
                .orElseThrow(() -> new ApplicationNotFound("Application with ID " + id + " not found"));
        application.setStatus(newStatus);
        return cardApplicationRepository.save(application);
    }

    private double calculateLimit(double annualIncome) {
        if (annualIncome >= 100000) return 50000;
        else if (annualIncome >= 70000) return 30000;
        else if (annualIncome >= 50000) return 20000;
        else return 10000;
    }

    @Override
    public void deleteCardApplication(Long id) {
        CardApplication application = cardApplicationRepository.findById(id)
            .orElseThrow(() -> new CustomExceptions("Card application with ID " + id + " not found"));

        cardApplicationRepository.delete(application);

        // Throwing a "success" message as a custom exception (if you really want to use exception for this)
        throw new CustomExceptions("Card application with ID " + id + " has been successfully deleted.");
    }
    @Override
    public CardApplication updateBalance(Long id, double amount, boolean isDebit) {
        CardApplication app = cardApplicationRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Application not found"));

        if (isDebit) {
            if (app.getAvailableBalance() < amount) {
                throw new RuntimeException("Insufficient balance");
            }
            app.setAvailableBalance(app.getAvailableBalance() - amount);
        } else {
            app.setAvailableBalance(app.getAvailableBalance() + amount);
        }

        return cardApplicationRepository.save(app);
    }



	}
