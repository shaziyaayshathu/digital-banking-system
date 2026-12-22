package com.example.banking.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

public class CustomerPatchRequestDTO {
	
	@Size(max = 40)
	private String firstName;
	
	@Size(max = 40)
	private String lastName;
	
	@Email
	@Size(max = 150)
	private String email;
	
	@Size(max = 15)
	private String phoneNumber;
	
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
