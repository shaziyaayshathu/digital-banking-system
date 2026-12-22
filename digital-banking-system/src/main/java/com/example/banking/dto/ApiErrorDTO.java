package com.example.banking.dto;

import java.time.LocalDateTime;

public class ApiErrorDTO {
	
	private int status;
	private String message;
	private String error;
	private LocalDateTime timestamp;
	
	
	
	public ApiErrorDTO(int status, String message, String error, LocalDateTime timestamp) {
		
		this.status = status;
		this.message = message;
		this.error = error;
		this.timestamp = timestamp;
	}
	public int getStatus() {
		return status;
	}
	
	public String getMessage() {
		return message;
	}
	
	public String getError() {
		return error;
	}
	
	public LocalDateTime getTimestamp() {
		return timestamp;
	}
	
	
	

}
