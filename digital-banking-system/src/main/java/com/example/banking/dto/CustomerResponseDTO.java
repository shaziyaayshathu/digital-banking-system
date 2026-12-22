package com.example.banking.dto;

public class CustomerResponseDTO {
	
	private final Long customerId;
	
	private final String firstName;
	
	private final String lastName;
	
	private final String email;
	
	private final String phoneNumber;
	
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
