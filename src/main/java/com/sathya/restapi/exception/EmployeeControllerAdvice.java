package com.sathya.restapi.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class EmployeeControllerAdvice {
	
	@ExceptionHandler(EmployeeNotFoundException.class) 
	
	public ResponseEntity<APIErrorResponse> handleNotFound(EmployeeNotFoundException ex)
	{
		APIErrorResponse apiErrorResponse = new APIErrorResponse();
		
		apiErrorResponse.setStatusCode(HttpStatus.NOT_FOUND.value());
		apiErrorResponse.setMessage(ex.getMessage());
		apiErrorResponse.setDateTime(LocalDateTime.now());
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
							 .header("Error info", "The empoyee not found")
							 .body(apiErrorResponse);
		
		
	}
}
