package com.example.banking.controller;


import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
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

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;


@RestController
@RequestMapping("/api")

public class CustomerController {
	
	private final CustomerService custService ;
	
	public CustomerController(CustomerService custService) {
		
		this.custService = custService;
	}
	
	@PostMapping("/customers")
	public ResponseEntity<CustomerResponseDTO> createCustomer(@Valid @RequestBody CustomerCreateRequestDTO customer) {
		
		CustomerResponseDTO response = custService.createCustomer(customer);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
		 
	}
	
	@GetMapping("/customers/{id}")
	public CustomerResponseDTO getCustomerById(@PathVariable Long id) {
		
			return custService.getCustomerById(id);
		 
	}
	
	@GetMapping("/customers")
	public Page<CustomerResponseDTO> getAllCustomers(@RequestParam(defaultValue = "0")@Min(0) int page,@RequestParam(defaultValue = "10") @Min(1) @Max(100) int size,@RequestParam(defaultValue = "firstName") String sortby,@RequestParam(defaultValue = "asc") String direction){
		
		return custService.getAllCustomers(page,size,sortby,direction);
	}
	
	@PutMapping("/customers/{id}")
	public CustomerResponseDTO updateCustomer(@Valid @RequestBody CustomerCreateRequestDTO cust,@PathVariable Long id) {
		
		return custService.updateCustomer(cust,id);
	}
	
	@DeleteMapping("/customers/{id}")
	public ResponseEntity<Void> deleteCustomerById(@PathVariable Long id) {
		
		custService.deleteCustomerById(id);
		
		return ResponseEntity.noContent().build();
	}
	
	@PatchMapping("/customers/{id}")
	public CustomerResponseDTO updateCustomerDetails(@Valid @RequestBody CustomerPatchRequestDTO customer,@PathVariable Long id) {
		
		return custService.updateCustomerDetails(customer, id);
	}

}
