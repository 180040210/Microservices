package com.transaction_history_service.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.tool.schema.internal.exec.GenerationTarget;
  
import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long cardApplicationId;
    private double amount;
    private LocalDateTime dateAndTime;
    private String description;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getCardApplicationId() {
		return cardApplicationId;
	}
	public void setCardApplicationId(Long cardApplicationId) {
		this.cardApplicationId = cardApplicationId;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	
	public LocalDateTime getDateAndTime() {
		return dateAndTime;
	}
	public void setDateAndTime(LocalDateTime dateAndTime) {
		this.dateAndTime = dateAndTime;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}


}
