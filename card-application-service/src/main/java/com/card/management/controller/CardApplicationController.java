package com.card.management.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.card.management.entity.ApplicationStatus;
import com.card.management.entity.CardApplication;
import com.card.management.service.CardApplicationService;
import org.springframework.web.bind.annotation.*;

import lombok.extern.java.Log;
import lombok.extern.slf4j.Slf4j;



@Slf4j
@RestController
@RequestMapping("/api/applications")

public class CardApplicationController {

    private final CardApplicationService cardApplicationService;

    public CardApplicationController(CardApplicationService cardApplicationService) {
        this.cardApplicationService = cardApplicationService;
    }

    
    @PostMapping
    public ResponseEntity<CardApplication> createApplication(@RequestBody CardApplication cardApplication) {
        CardApplication created = cardApplicationService.createCardApplication(cardApplication);
        
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    // ✅ Get application by ID
    @GetMapping("/{id}")
    public ResponseEntity<CardApplication> getApplicationById(@PathVariable Long id) {
        CardApplication application = cardApplicationService.getBYId(id);
        return ResponseEntity.ok(application);
    }

    // ✅ Update status of an application
    @PutMapping("/{id}/status")
    public ResponseEntity<CardApplication> updateApplicationStatus(
            @PathVariable Long id,
            @RequestParam ApplicationStatus status) {
        CardApplication updated = cardApplicationService.updateStatus(id, status);
        return ResponseEntity.ok(updated);
    }

    // ✅ Delete an application
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCardApplication(@PathVariable Long id) {
        cardApplicationService.deleteCardApplication(id);
        return ResponseEntity.ok("Card application with ID " + id + " deleted successfully.");
    }

    @PutMapping("/{id}/balance")
    public ResponseEntity<CardApplication> updateBalance(
            @PathVariable Long id,
            @RequestParam double amount,                  // must be 'amount'
            @RequestParam(defaultValue = "true") boolean isDebit) {  // optional flag for debit/credit

        CardApplication updated = cardApplicationService.updateBalance(id, amount, isDebit);
        return ResponseEntity.ok(updated);
    }

}
