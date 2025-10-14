package com.card.management.exceptions;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ApplicationNotFound.class)
	public ResponseEntity<Map<String, Object>> applicationNotFound (ApplicationNotFound ex){
		Map<String, Object> error =  new HashMap<>();
		error.put("Time Stamp ", LocalDateTime.now());
		error.put("message", ex.getMessage());
		error.put("status ", HttpStatus.NOT_FOUND.value());
		return new ResponseEntity<Map<String,Object>>(error,HttpStatus.INTERNAL_SERVER_ERROR);
	}
	@ExceptionHandler(CustomExceptions.class)
	public ResponseEntity<Map<String, Object>> customException(CustomExceptions ex){
		Map<String, Object> customExcepton = new HashMap<String, Object>();
		customExcepton.put("Time Stamp ",LocalDateTime.now() );
		customExcepton.put("Message: ", ex.getMessage());
		return new ResponseEntity<Map<String,Object>>(customExcepton,HttpStatus.OK);
	}
}
