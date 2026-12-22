package com.example.banking.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CustomerCreateRequestDTO {
	
	@NotBlank(message="First Name required")
	@Size(max = 40)
	private final String firstName;
	@Size(max = 40)
	private final String lastName;
	
	@Email
	@Size(max = 150)
	@NotBlank(message = "Email required")
	private final String email;
	
	@Size(max = 15)
	private final String phoneNumber;
	
	private final String status;

	public CustomerCreateRequestDTO(String firstName, String lastName, String email, String phoneNumber,
			String status) {
		
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.phoneNumber = phoneNumber;
		this.status = status;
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
