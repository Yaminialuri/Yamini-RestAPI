package com.sathya.restapi.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.MethodArgumentNotValidException;


@RestControllerAdvice
public class MethodArgumentControllerAdvice {
	
	@ExceptionHandler(MethodArgumentNotValidException.class) 
	
	public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex)
	{
		Map<String, String> errors = new HashMap<>();

		
		//collect field Errors
		ex.getBindingResult()
		  .getAllErrors()
		  .forEach(error -> {
            String fieldName = ((FieldError) error).getField();
            String message = error.getDefaultMessage();
            errors.put(fieldName, message);
        });
		
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							 .header("Error info", "Enter valid data")
							 .body(errors);
	}
}

