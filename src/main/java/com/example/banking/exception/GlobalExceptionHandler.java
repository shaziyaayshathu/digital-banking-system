package com.example.banking.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.banking.dto.ApiErrorDTO;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(DuplicateEmailException.class)
	public ResponseEntity<ApiErrorDTO> duplicateEmailCheck(DuplicateEmailException ex) {
		
		ApiErrorDTO apiError = new ApiErrorDTO(HttpStatus.CONFLICT.value(),ex.getMessage(),HttpStatus.CONFLICT.getReasonPhrase(),LocalDateTime.now());
		
		return ResponseEntity.status(HttpStatus.CONFLICT).body(apiError);
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiErrorDTO> methodArgumentNotValid(MethodArgumentNotValidException ex) {
		
		String errorMessage = ex.getBindingResult()
		        .getFieldErrors()
		        .stream()
		        .findFirst()
		        .map(error -> error.getDefaultMessage())
		        .orElse("Invalid request");
		
		ApiErrorDTO apiError = new ApiErrorDTO(HttpStatus.BAD_REQUEST.value(),
				errorMessage,
				HttpStatus.BAD_REQUEST.getReasonPhrase(),
				LocalDateTime.now());
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiError);
	}
	@ExceptionHandler(CustomerNotFoundException.class)
	public ResponseEntity<ApiErrorDTO> customerNotFound(CustomerNotFoundException ex){
		
		ApiErrorDTO error = new ApiErrorDTO(HttpStatus.NOT_FOUND.value(), ex.getMessage(), HttpStatus.NOT_FOUND.getReasonPhrase(), LocalDateTime.now());
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
	}
	
	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<ApiErrorDTO> handleIllegalArgumentException(IllegalArgumentException ex) {
		
		String errorMessage = ex.getMessage();
		        
		
		ApiErrorDTO apiError = new ApiErrorDTO(HttpStatus.BAD_REQUEST.value(),
				errorMessage,
				HttpStatus.BAD_REQUEST.getReasonPhrase(),
				LocalDateTime.now());
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiError);
	}

}
