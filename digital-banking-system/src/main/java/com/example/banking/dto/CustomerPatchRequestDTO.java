package com.example.banking.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

public class CustomerPatchRequestDTO {
	
	@Schema(description="Customer's first name",
			example="John",
			 requiredMode = Schema.RequiredMode.NOT_REQUIRED
			)
	@Size(max = 40)
	private String firstName;
	
	@Schema(description="Customer's last name",
			example="Varghese",
			 requiredMode = Schema.RequiredMode.NOT_REQUIRED
			)
	@Size(max = 40)
	private String lastName;
	
	@Schema(description="Customer's email",
			example="john@gmail.com",
			 requiredMode = Schema.RequiredMode.NOT_REQUIRED
			)
	@Email
	@Size(max = 150)
	private String email;
	
	@Schema(description="Customer's contact number",
			example="+971562345789",
			 requiredMode = Schema.RequiredMode.NOT_REQUIRED
			)
	@Size(max = 15)
	private String phoneNumber;
	
	@Schema(description="Customer's status",
			example="ACTIVE",
			 requiredMode = Schema.RequiredMode.NOT_REQUIRED
			)
	private String status;	

	public CustomerPatchRequestDTO() {
		
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	
	

}
