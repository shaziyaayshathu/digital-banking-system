package com.example.banking.dto;

import io.swagger.v3.oas.annotations.media.Schema;

public class CustomerResponseDTO {
	
	@Schema(description = "Unique identifier of the customer", example = "101")
	private final Long customerId;
	
	@Schema(description = "Customer's first name", example = "Rahul")
	private final String firstName;

	@Schema(description = "Customer's last name", example = "Sharma")
	private final String lastName;

	@Schema(description = "Customer's registered email address", example = "rahul@gmail.com")
	private final String email;

	@Schema(description = "Customer's contact number", example = "+971501234567")
	private final String phoneNumber;

	@Schema(description = "Current status of the customer", example = "ACTIVE")
	private final String status;

	public CustomerResponseDTO(Long customerId, String firstName, String lastName, String email, String phoneNumber, String status) {
		
		this.customerId = customerId;
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.phoneNumber = phoneNumber;
		this.status = status;
	}

	public Long getCustomerId() {
		return customerId;
	}

	public String getFirstName() {
		return firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public String getEmail() {
		return email;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public String getStatus() {
		return status;
	}
	

}
