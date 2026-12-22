package com.example.banking.service;


import org.springframework.data.domain.Page;

import com.example.banking.dto.CustomerCreateRequestDTO;
import com.example.banking.dto.CustomerPatchRequestDTO;
import com.example.banking.dto.CustomerResponseDTO;


public interface CustomerService {
	
	public CustomerResponseDTO createCustomer(CustomerCreateRequestDTO  customer);

	CustomerResponseDTO getCustomerById(Long id);
	
	Page<CustomerResponseDTO> getAllCustomers(int page,int size,String sortby,String direction);
	
	CustomerResponseDTO updateCustomer(CustomerCreateRequestDTO  customer,Long id);
	
	void deleteCustomerById(Long id);
	
	CustomerResponseDTO updateCustomerDetails(CustomerPatchRequestDTO  customer,Long id);
}
