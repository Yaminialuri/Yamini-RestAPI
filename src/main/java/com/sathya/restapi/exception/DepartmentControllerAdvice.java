package com.sathya.restapi.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class DepartmentControllerAdvice {
	
	@ExceptionHandler(IllegalDepartmentArgumentException.class) 
	public ResponseEntity<APIErrorResponse> handleNotFound(IllegalDepartmentArgumentException de)
	{
		APIErrorResponse apiErrorResponse = new APIErrorResponse();
		
		apiErrorResponse.setStatusCode(HttpStatus.BAD_REQUEST.value());
		apiErrorResponse.setMessage(de.getMessage());
		apiErrorResponse.setDateTime(LocalDateTime.now());
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							 .header("Error info", "The empoyee not found")
							 .body(apiErrorResponse);
		
		
	}
}
