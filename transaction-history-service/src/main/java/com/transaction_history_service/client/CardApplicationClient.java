package com.transaction_history_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.transaction_history_service.dto.CardApplication;

@FeignClient(name = "card-application-service")
public interface CardApplicationClient {
    @GetMapping("/api/applications/{id}")
    CardApplication getCardApplication(@PathVariable("id") Long id);
    @PutMapping("/api/applications/{id}/balance")
    CardApplication updateAvailableBalance(
        @PathVariable("id") Long id,
        @RequestParam("amount") Double amount,     // MUST match controller
        @RequestParam(name = "isDebit", defaultValue = "true") Boolean isDebit
    );

}
