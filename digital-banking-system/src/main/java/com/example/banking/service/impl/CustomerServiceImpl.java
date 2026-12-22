package com.example.banking.service.impl;


import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.banking.dto.CustomerCreateRequestDTO;
import com.example.banking.dto.CustomerPatchRequestDTO;
import com.example.banking.dto.CustomerResponseDTO;
import com.example.banking.entity.Customer;
import com.example.banking.exception.CustomerNotFoundException;
import com.example.banking.exception.DuplicateEmailException;
import com.example.banking.repository.CustomerRepository;
import com.example.banking.service.CustomerService;

@Service
public class CustomerServiceImpl implements CustomerService{
	
	private final CustomerRepository repository;
	
	private static final Set<String> ALLOWED_SORT_FIELDS =
	        Set.of("customerId", "firstName", "lastName", "email", "status");

	public CustomerServiceImpl(CustomerRepository repository) {
	    this.repository = repository;
	}

	@Override
	public CustomerResponseDTO createCustomer(CustomerCreateRequestDTO  customerRequestDTO) {
		
		 if (repository.existsByEmail(customerRequestDTO.getEmail())) {
		        throw new  DuplicateEmailException("Email already exists!");
		    }
		 
		 Customer customer = new Customer();
		 
		 customer.setFirstName(customerRequestDTO.getFirstName());
		 customer.setLastName(customerRequestDTO.getLastName());
		 customer.setEmail(customerRequestDTO.getEmail());
		 customer.setPhoneNumber(customerRequestDTO.getPhoneNumber());
		 customer.setStatus(customerRequestDTO.getStatus());
		 customer = repository.save(customer);
		 
		 CustomerResponseDTO customerDTO = new CustomerResponseDTO(customer.getCustomerId(),customer.getFirstName(),customer.getLastName(),customer.getEmail(),customer.getPhoneNumber(),customer.getStatus());

		 return customerDTO;
		
	}

	@Override
	public CustomerResponseDTO getCustomerById(Long id) {
		
		Customer cust = repository.findById(id).orElseThrow(()-> new CustomerNotFoundException("Customer Not Found !"));
		CustomerResponseDTO customerDTO = new CustomerResponseDTO(cust.getCustomerId(),cust.getFirstName(),cust.getLastName(),cust.getEmail(),cust.getPhoneNumber(),cust.getStatus());

		 return customerDTO;
	}

	@Override
	public Page<CustomerResponseDTO> getAllCustomers(int page,int size,String sortby,String direction) {
		
		if (!ALLOWED_SORT_FIELDS.contains(sortby)) {
		    throw new IllegalArgumentException("Invalid sorting field: " + sortby);
		}
		if (!direction.equalsIgnoreCase("asc")
		        && !direction.equalsIgnoreCase("desc")) {
		    throw new IllegalArgumentException("Invalid sorting direction: " + direction);
		}
		
		Sort sort = Sort.by(direction.equalsIgnoreCase("asc") ? Sort.Direction.ASC :Sort.Direction.DESC , sortby);
		
//		Sort sort = Sort.by(Sort.Direction.ASC, sortby);
		
		Pageable pageable =  PageRequest.of(page, size ,sort);
		Page<Customer> customerPage = repository.findAll(pageable);
				
//		List<CustomerResponseDTO> customerDTOList =  new ArrayList<CustomerResponseDTO>() ;
		
//		for(Customer customer : customerPage.getContent()) {
			
//			customerDTOList.add(new CustomerResponseDTO(customer.getCustomerId(), customer.getFirstName(), customer.getLastName(), customer.getEmail(),customer.getPhoneNumber(),customer.getStatus()));
			
			return customerPage.map(customer ->
		    new CustomerResponseDTO(
		        customer.getCustomerId(),
		        customer.getFirstName(),
		        customer.getLastName(),
		        customer.getEmail(),
		        customer.getPhoneNumber(),
		        customer.getStatus()
		    )
		);
//		}
//		return customerDTOList;
	}

	@Override
	public CustomerResponseDTO updateCustomer(CustomerCreateRequestDTO customer,Long id) {
		
		Customer cust = repository.findById(id).orElseThrow(()-> new CustomerNotFoundException("Customer Not Found !"));
		
		
		cust.setFirstName(customer.getFirstName());
		cust.setLastName(customer.getLastName());
		if(repository.existsByEmailAndCustomerIdNot(customer.getEmail(), id))
				throw new DuplicateEmailException("Duplicate email");
			cust.setEmail(customer.getEmail());
		cust.setPhoneNumber(customer.getPhoneNumber());
		cust.setStatus(customer.getStatus());
		cust = repository.save(cust);
		
		 CustomerResponseDTO customerDTO = new CustomerResponseDTO(cust.getCustomerId(),cust.getFirstName(),cust.getLastName(),cust.getEmail(),cust.getPhoneNumber(),cust.getStatus());

		 return customerDTO;
		
	}

	@Override
	public void deleteCustomerById(Long id) {
		
		Customer cust = repository.findById(id).orElseThrow(()-> new CustomerNotFoundException("Customer does not exist !"));
		
		repository.delete(cust);
		
	}

	@Override
	public CustomerResponseDTO updateCustomerDetails(CustomerPatchRequestDTO  customer, Long id) {
		
		Customer cust = repository.findById(id).orElseThrow(()-> new CustomerNotFoundException("Customer Not Found !"));
		
		if(customer.getFirstName() != null)
			cust.setFirstName(customer.getFirstName());
		if(customer.getLastName()!= null)
			cust.setLastName(customer.getLastName());
		if(customer.getEmail() != null) {
			
			if(repository.existsByEmailAndCustomerIdNot(customer.getEmail(), id))
				throw new DuplicateEmailException("Duplicate email");
			cust.setEmail(customer.getEmail());
		}
		if(customer.getPhoneNumber() != null)
			cust.setPhoneNumber(customer.getPhoneNumber());
		
		if (customer.getStatus() != null)
		    cust.setStatus(customer.getStatus());
		
		cust = repository.save(cust);
		
		CustomerResponseDTO customerDTO = new CustomerResponseDTO(cust.getCustomerId(),cust.getFirstName(),cust.getLastName(),cust.getEmail(),cust.getPhoneNumber(),cust.getStatus());

		 return customerDTO;
		
	}

}
