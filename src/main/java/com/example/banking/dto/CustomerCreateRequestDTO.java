package com.example.banking.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CustomerCreateRequestDTO {
	@Schema(description = "Customer's first name",
		    example = "Rahul",
		    requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message="First Name required")
	@Size(max = 40)
	private final String firstName;
	
	@Schema(
		    description = "Customer's last name",
		    example = "Sharma"
		)
	@Size(max = 40)
	private final String lastName;
	
	@Schema(
		    description = "Customer's email address",
		    example = "rahul@gmail.com",
		    requiredMode = Schema.RequiredMode.REQUIRED
		)
	@Email
	@Size(max = 150)
	@NotBlank(message = "Email required")
	private final String email;
	
	@Schema(
		    description = "Customer's contact number",
		    example = "+971501234567"
		)
	@Size(max = 15)
	private final String phoneNumber;
	
	@Schema(
		    description = "Customer account status",
		    example = "ACTIVE"
		)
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
