package com.example.banking.controller;


import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.banking.dto.CustomerCreateRequestDTO;
import com.example.banking.dto.CustomerPatchRequestDTO;
import com.example.banking.dto.CustomerResponseDTO;

import com.example.banking.service.CustomerService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

@Tag(name = "Customer Management", description = "APIs for managing bank customers")
@RestController
@RequestMapping("/api")

public class CustomerController {
	
	private final CustomerService custService ;
	
	public CustomerController(CustomerService custService) {
		
		this.custService = custService;
	}

	@Operation(
		    summary = "Create a new customer",
		    description = "Creates a new bank customer using the supplied customer details"
		)
		@ApiResponses(value = {
		    @ApiResponse(responseCode = "201", description = "Customer created successfully"),
		    @ApiResponse(responseCode = "400", description = "Invalid customer details"),
		    @ApiResponse(responseCode = "409", description = "Customer email already exists")
		})
	@PostMapping("/customers")
	public ResponseEntity<CustomerResponseDTO> createCustomer(@Valid @RequestBody CustomerCreateRequestDTO customer) {
		
		CustomerResponseDTO response = custService.createCustomer(customer);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
		 
	}
	
	@Operation(
		    summary = "Get customer by ID",
		    description = "Retrieves customer details using the customer's unique ID"
		)
		@ApiResponses(value = {
		    @ApiResponse(responseCode = "200", description = "Customer retrieved successfully"),
		    @ApiResponse(responseCode = "404", description = "Customer not found")
		})
	@GetMapping("/customers/{id}")
	public CustomerResponseDTO getCustomerById(@PathVariable Long id) {
		
			return custService.getCustomerById(id);
		 
	}
	
	@Operation(
		    summary = "Get all customers",
		    description = "Retrieves a paginated and sorted list of customers"
		)
		@ApiResponses(value = {
		    @ApiResponse(responseCode = "200", description = "Customer list retrieved successfully"),
		    @ApiResponse(responseCode = "400", description = "Invalid pagination or sorting parameters")
		})
	@GetMapping("/customers")
	public Page<CustomerResponseDTO> getAllCustomers(@RequestParam(defaultValue = "0")@Min(0) int page,@RequestParam(defaultValue = "10") @Min(1) @Max(100) int size,@RequestParam(defaultValue = "firstName") String sortby,@RequestParam(defaultValue = "asc") String direction){
		
		return custService.getAllCustomers(page,size,sortby,direction);
	}
	
	@Operation(
		    summary = "Update customer",
		    description = "Replaces the customer's existing information with the supplied details"
		)
		@ApiResponses(value = {
		    @ApiResponse(responseCode = "200", description = "Customer updated successfully"),
		    @ApiResponse(responseCode = "400", description = "Invalid customer details"),
		    @ApiResponse(responseCode = "404", description = "Customer not found"),
		    @ApiResponse(responseCode = "409", description = "Customer email already exists")
		})
	@PutMapping("/customers/{id}")
	public CustomerResponseDTO updateCustomer(@Valid @RequestBody CustomerCreateRequestDTO cust,@PathVariable Long id) {
		
		return custService.updateCustomer(cust,id);
	}
	
	@Operation(
		    summary = "Delete customer",
		    description = "Deletes a customer using the customer's unique ID"
		)
		@ApiResponses(value = {
		    @ApiResponse(responseCode = "204", description = "Customer deleted successfully"),
		    @ApiResponse(responseCode = "404", description = "Customer not found")
		})
	@DeleteMapping("/customers/{id}")
	public ResponseEntity<Void> deleteCustomerById(@PathVariable Long id) {
		
		custService.deleteCustomerById(id);
		
		return ResponseEntity.noContent().build();
	}
	
	@Operation(
		    summary = "Partially update customer",
		    description = "Updates only the supplied customer fields"
		)
		@ApiResponses(value = {
		    @ApiResponse(responseCode = "200", description = "Customer updated successfully"),
		    @ApiResponse(responseCode = "400", description = "Invalid customer details"),
		    @ApiResponse(responseCode = "404", description = "Customer not found"),
		    @ApiResponse(responseCode = "409", description = "Customer email already exists")
		})
	@PatchMapping("/customers/{id}")
	public CustomerResponseDTO updateCustomerDetails(@Valid @RequestBody CustomerPatchRequestDTO customer,@PathVariable Long id) {
		
		return custService.updateCustomerDetails(customer, id);
	}

}
