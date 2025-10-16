package com.loan.transaction.service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class LoanTransactionServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(LoanTransactionServiceApplication.class, args);
	}

}
