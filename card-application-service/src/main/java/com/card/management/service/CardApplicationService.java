package com.card.management.service;

import com.card.management.entity.ApplicationStatus;
import com.card.management.entity.CardApplication;

public interface CardApplicationService {
    CardApplication createCardApplication(CardApplication cardApplication);
    CardApplication getBYId(Long id);
    boolean isEligible(CardApplication cardApplication);
    CardApplication updateStatus(Long id, ApplicationStatus newStatus);
    public void deleteCardApplication(Long id);
	CardApplication updateBalance(Long id, double amount, boolean isDebit);
}
