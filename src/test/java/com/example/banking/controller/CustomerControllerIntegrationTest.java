package com.example.banking.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.example.banking.dto.CustomerCreateRequestDTO;
import com.example.banking.dto.CustomerPatchRequestDTO;
import com.example.banking.entity.Customer;
import com.example.banking.repository.CustomerRepository;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.transaction.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class CustomerControllerIntegrationTest {
	
	@Autowired
	private MockMvc mockMvc;
	
	@Autowired
	private ObjectMapper objectMapper;
	
	@Autowired
	CustomerRepository customerRepository;
	
	
	@Test
	void createCustomer_shouldReturnCreatedStatusAndCustomerDetails() throws Exception {
	
		CustomerCreateRequestDTO request = new CustomerCreateRequestDTO("Rahul", "Nair", "rahultestingrnair@gmail.com", "+97189562314", "ACTIVE");
		
		String requestJson = objectMapper.writeValueAsString(request);
		
		mockMvc.perform(post("/api/customers")
		        .contentType(MediaType.APPLICATION_JSON)
		        .content(requestJson))
		        .andExpect(status().isCreated())
		        .andExpect(jsonPath("$.firstName").value("Rahul"))
		        .andExpect(jsonPath("$.lastName").value("Nair"))
		        .andExpect(jsonPath("$.email").value("rahultestingrnair@gmail.com"))
		        .andExpect(jsonPath("$.phoneNumber").value("+97189562314"))
		        .andExpect(jsonPath("$.status").value("ACTIVE"));
	}
	
	@Test
	void createCustomer_shouldReturnBadRequestWhenFirstNameIsBlank () throws Exception{
		
		CustomerCreateRequestDTO request = new CustomerCreateRequestDTO("", "Nair", "rahultestnair@gmail.com", "+97189562314", "ACTIVE");
		
		String requestJson = objectMapper.writeValueAsString(request);
		
		mockMvc.perform(post("/api/customers")
		        .contentType(MediaType.APPLICATION_JSON)
		        .content(requestJson))
		        .andExpect(status().isBadRequest());
		        
	}
	
	@Test
	void createCustomer_shouldReturnConflictWhenEmailAlreadyExists() throws Exception{
		
		CustomerCreateRequestDTO request1 = new CustomerCreateRequestDTO("Rahul", "Nair", "rahulm1.test1.nair@gmail.com", "+97189562314", "ACTIVE");
		
		CustomerCreateRequestDTO request2 = new CustomerCreateRequestDTO("RahulM", "Nair", "rahulm1.test1.nair@gmail.com", "+97189562314", "ACTIVE");
		
		String requestJson1 = objectMapper.writeValueAsString(request1);
		
		String requestJson2 = objectMapper.writeValueAsString(request2);
		
		mockMvc.perform(post("/api/customers")
		        .contentType(MediaType.APPLICATION_JSON)
		        .content(requestJson1))
		        .andExpect(status().isCreated());
		        
		
		mockMvc.perform(post("/api/customers")
		        .contentType(MediaType.APPLICATION_JSON)
		        .content(requestJson2))
		        .andExpect(status().isConflict());
		        
	}
	
	@Test
	void getCustomerById_shouldReturnCustomerWhenFound () throws Exception{
		
		Customer customer = new Customer();
		
		customer.setFirstName("Aryan");
		customer.setLastName("Menon");
		customer.setEmail("aryan@gmail.com");
		customer.setPhoneNumber("+97158496321");
		customer.setStatus("ACTIVE");
		
		customer = customerRepository.save(customer);
		
		mockMvc.perform(get("/api/customers/{id}",customer.getCustomerId()))
		        .andExpect(status().isOk())
		        .andExpect(jsonPath("$.firstName").value("Aryan"))
		        .andExpect(jsonPath("$.lastName").value("Menon"))
		        .andExpect(jsonPath("$.email").value("aryan@gmail.com"))
		        .andExpect(jsonPath("$.phoneNumber").value("+97158496321"))
		        .andExpect(jsonPath("$.status").value("ACTIVE"));
		        
	}
	
	@Test
	void getCustomerById_shouldReturnNotFoundWhenCustomerDoesNotExist() throws Exception{
		mockMvc.perform(get("/api/customers/{id}",123L))
		        .andExpect(status().isNotFound());
		        
	}
	
	@Test
	void getCustomerById_shouldReturnBadRequestWhenIdIsNotNumeric() throws Exception {

	    mockMvc.perform(get("/api/customers/{id}", "abc"))
	            .andExpect(status().isBadRequest());
	}
	
	@Test
	void getCustomerById_shouldReturnNotFoundWhenIdIsZero() throws Exception {

	    mockMvc.perform(get("/api/customers/{id}", 0L))
	            .andExpect(status().isNotFound());
	}
	
	@Test
	void getCustomerById_shouldReturnNotFoundWhenIdIsNegative() throws Exception {

	    mockMvc.perform(get("/api/customers/{id}", -1L))
	            .andExpect(status().isNotFound());
	}

	@Test
	void getAllCustomers_shouldReturnCustomersSuccessfully() throws Exception {

	    Customer customer = new Customer();
	    customer.setFirstName("Rahul");
	    customer.setLastName("Sharma");
	    customer.setEmail("rahul.getall@gmail.com");
	    customer.setPhoneNumber("+971501234567");
	    customer.setStatus("ACTIVE");

	    customerRepository.save(customer);

	    mockMvc.perform(get("/api/customers"))
	            .andExpect(status().isOk())
	            .andExpect(jsonPath("$.content").isArray())
	            .andExpect(jsonPath("$.content.length()").value(1))
	            .andExpect(jsonPath("$.content[0].firstName").value("Rahul"));
	}
	
	@Test
	void getAllCustomers_shouldReturnPaginatedResults() throws Exception {
		
		 Customer customer = new Customer();
		    customer.setFirstName("Rahul");
		    customer.setLastName("Sharma");
		    customer.setEmail("rahul.getall@gmail.com");
		    customer.setPhoneNumber("+971501234567");
		    customer.setStatus("ACTIVE");

		    customerRepository.save(customer);

	    mockMvc.perform(get("/api/customers")
	            .param("page", "0")
	            .param("size", "1"))
	            .andExpect(status().isOk())
	            .andExpect(jsonPath("$.size").value(1))
	            .andExpect(jsonPath("$.number").value(0))
	            .andExpect(jsonPath("$.content.length()").value(1));
	}
	
	@Test
	void getAllCustomers_shouldReturnCustomersSortedByFirstNameAscending() throws Exception {

	    Customer customer1 = new Customer();
	    customer1.setFirstName("Zoya");
	    customer1.setLastName("Khan");
	    customer1.setEmail("zoya.sort@gmail.com");
	    customer1.setStatus("ACTIVE");
	    customerRepository.save(customer1);

	    Customer customer2 = new Customer();
	    customer2.setFirstName("Aryan");
	    customer2.setLastName("Menon");
	    customer2.setEmail("aryan.sort@gmail.com");
	    customer2.setStatus("ACTIVE");
	    customerRepository.save(customer2);

	    mockMvc.perform(get("/api/customers")
	            .param("sortby", "firstName")
	            .param("direction", "asc"))
	            .andExpect(status().isOk())
	            .andExpect(jsonPath("$.content[0].firstName").value("Aryan"))
	            .andExpect(jsonPath("$.content[1].firstName").value("Zoya"));
	}
	
	@Test
	void getAllCustomers_shouldReturnCustomersSortedByFirstNameDescending() throws Exception {

	    Customer customer1 = new Customer();
	    customer1.setFirstName("Aryan");
	    customer1.setLastName("Menon");
	    customer1.setEmail("aryan.desc@gmail.com");
	    customer1.setStatus("ACTIVE");
	    customerRepository.save(customer1);

	    Customer customer2 = new Customer();
	    customer2.setFirstName("Zoya");
	    customer2.setLastName("Khan");
	    customer2.setEmail("zoya.desc@gmail.com");
	    customer2.setStatus("ACTIVE");
	    customerRepository.save(customer2);

	    mockMvc.perform(get("/api/customers")
	            .param("sortby", "firstName")
	            .param("direction", "desc"))
	            .andExpect(status().isOk())
	            .andExpect(jsonPath("$.content[0].firstName").value("Zoya"))
	            .andExpect(jsonPath("$.content[1].firstName").value("Aryan"));
	}
	
	@Test
	void getAllCustomers_shouldReturnBadRequestWhenPageIsNegative() throws Exception {

	    mockMvc.perform(get("/api/customers")
	            .param("page", "-1"))
	            .andExpect(status().isBadRequest());
	}
	
	@Test
	void getAllCustomers_shouldReturnBadRequestWhenPageSizeIsZero() throws Exception {

	    mockMvc.perform(get("/api/customers")
	            .param("size", "0"))
	            .andExpect(status().isBadRequest());
	}
	
	@Test
	void getAllCustomers_shouldReturnBadRequestWhenPageSizeExceedsMaximum() throws Exception {

	    mockMvc.perform(get("/api/customers")
	            .param("size", "101"))
	            .andExpect(status().isBadRequest());
	}
	
	@Test
	void getAllCustomers_shouldReturnBadRequestWhenSortFieldIsInvalid() throws Exception {

	    mockMvc.perform(get("/api/customers")
	            .param("sortby", "invalidField"))
	            .andExpect(status().isBadRequest());
	}
	
	@Test
	void updateCustomer_shouldUpdateCustomerDetailsSuccessfully() throws Exception{
		
		Customer customer1 = new Customer();
	    customer1.setFirstName("Aryan");
	    customer1.setLastName("Menon");
	    customer1.setEmail("aryan.desc@gmail.com");
	    customer1.setStatus("ACTIVE");
	    
	    customer1 = customerRepository.save(customer1);
	    
	    CustomerCreateRequestDTO request = new CustomerCreateRequestDTO("Aryan", "Nair", "aryan.desc@gmail.com", "+9719865741", "ACTIVE");
	    
	    String requestJson = objectMapper.writeValueAsString(request);
	    
	    mockMvc.perform(put("/api/customers/{id}",customer1.getCustomerId())
	    .contentType(MediaType.APPLICATION_JSON)
        .content(requestJson))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.firstName").value("Aryan"))
        .andExpect(jsonPath("$.lastName").value("Nair"))
        .andExpect(jsonPath("$.email").value("aryan.desc@gmail.com"))
        .andExpect(jsonPath("$.phoneNumber").value("+9719865741"))
        .andExpect(jsonPath("$.status").value("ACTIVE"));
	    
	    mockMvc.perform(get("/api/customers/{id}",customer1.getCustomerId()))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.firstName").value("Aryan"))
        .andExpect(jsonPath("$.lastName").value("Nair"))
        .andExpect(jsonPath("$.email").value("aryan.desc@gmail.com"))
        .andExpect(jsonPath("$.phoneNumber").value("+9719865741"))
        .andExpect(jsonPath("$.status").value("ACTIVE"));
	    
	}
	
	@Test
	void updateCustomer_shouldReturnNotFoundWhenCustomerDoesNotExist() throws Exception {

	    CustomerCreateRequestDTO request =
	            new CustomerCreateRequestDTO(
	                    "Aryan",
	                    "Nair",
	                    "aryan.notfound@gmail.com",
	                    "+9719865741",
	                    "ACTIVE"
	            );

	    String requestJson = objectMapper.writeValueAsString(request);

	    mockMvc.perform(put("/api/customers/{id}", Long.MAX_VALUE)
	            .contentType(MediaType.APPLICATION_JSON)
	            .content(requestJson))
	            .andExpect(status().isNotFound());
	}
	
	@Test
	void updateCustomer_shouldReturnConflictWhenEmailAlreadyExists() throws Exception {

		Customer customer1 = new Customer();
	    customer1.setFirstName("Aryan");
	    customer1.setLastName("Menon");
	    customer1.setEmail("aryan.desc@gmail.com");
	    customer1.setStatus("ACTIVE");
	    customer1 = customerRepository.save(customer1);

	    Customer customer2 = new Customer();
	    customer2.setFirstName("Zoya");
	    customer2.setLastName("Khan");
	    customer2.setEmail("zoya.desc@gmail.com");
	    customer2.setStatus("ACTIVE");
	    customer2 = customerRepository.save(customer2);
	    
	    CustomerCreateRequestDTO request =
	            new CustomerCreateRequestDTO(
	                    "Zoya",
	                    "Khan",
	                    "aryan.desc@gmail.com",
	                    "+9719865741",
	                    "ACTIVE"
	            );
	    
	    String requestJson = objectMapper.writeValueAsString(request);

	    mockMvc.perform(put("/api/customers/{id}",customer2.getCustomerId())
	    	    .contentType(MediaType.APPLICATION_JSON)
	            .content(requestJson))
	            .andExpect(status().isConflict());
	}
	
	@Test
	void updateCustomer_shouldReturnBadRequestWhenFirstNameIsBlank() throws Exception {

	    Customer customer = new Customer();
	    customer.setFirstName("Aryan");
	    customer.setLastName("Menon");
	    customer.setEmail("aryan.put.validation@gmail.com");
	    customer.setStatus("ACTIVE");

	    customer = customerRepository.save(customer);

	    CustomerCreateRequestDTO request =
	            new CustomerCreateRequestDTO(
	                    "",
	                    "Nair",
	                    "aryan.put.validation@gmail.com",
	                    "+9719865741",
	                    "ACTIVE"
	            );

	    String requestJson = objectMapper.writeValueAsString(request);

	    mockMvc.perform(put("/api/customers/{id}", customer.getCustomerId())
	            .contentType(MediaType.APPLICATION_JSON)
	            .content(requestJson))
	            .andExpect(status().isBadRequest());
	}
	
	@Test
	void updateCustomer_shouldNotUpdateCustomerWhenEmailAlreadyExists() throws Exception {

		Customer customer1 = new Customer();
	    customer1.setFirstName("Aryan");
	    customer1.setLastName("Menon");
	    customer1.setEmail("aryan.desc@gmail.com");
	    customer1.setStatus("ACTIVE");
	    customer1 = customerRepository.save(customer1);

	    Customer customer2 = new Customer();
	    customer2.setFirstName("Zoya");
	    customer2.setLastName("Khan");
	    customer2.setEmail("zoya.desc@gmail.com");
	    customer2.setStatus("ACTIVE");
	    customer2 = customerRepository.save(customer2);
	    
	    CustomerCreateRequestDTO request =
	            new CustomerCreateRequestDTO(
	                    "Zoya",
	                    "Khan",
	                    "aryan.desc@gmail.com",
	                    "+9719865741",
	                    "ACTIVE"
	            );
	    
	    String requestJson = objectMapper.writeValueAsString(request);

	    mockMvc.perform(put("/api/customers/{id}",customer2.getCustomerId())
	    	    .contentType(MediaType.APPLICATION_JSON)
	            .content(requestJson))
	            .andExpect(status().isConflict());
	    
	    mockMvc.perform(get("/api/customers/{id}",customer2.getCustomerId()))
        .andExpect(status().isOk())
	            .andExpect(jsonPath("$.firstName").value("Zoya"))
	            .andExpect(jsonPath("$.lastName").value("Khan"))
	            .andExpect(jsonPath("$.email").value("zoya.desc@gmail.com"))	
	            .andExpect(jsonPath("$.phoneNumber").doesNotExist())
	            .andExpect(jsonPath("$.status").value("ACTIVE"));
	}
	@Test
	void deleteCustomer__shouldReturnNotFoundWhenCustomerDoesNotExist() throws Exception {
		
		 mockMvc.perform(delete("/api/customers/{id}",123L))
		    	   .andExpect(status().isNotFound());
		
	}
	
	@Test
	void deleteCustomer_shouldReturnSuccessNoContentWhenDeletedSuccessfully() throws Exception{
		
		Customer customer = new Customer();
		customer.setFirstName("Aryan");
		customer.setLastName("Menon");
		customer.setEmail("aryan.desc@gmail.com");
		customer.setStatus("ACTIVE");
		customer = customerRepository.save(customer);
		
		mockMvc.perform(delete("/api/customers/{id}",customer.getCustomerId()))
 	   .andExpect(status().isNoContent());
		
		mockMvc.perform(get("/api/customers/{id}",customer.getCustomerId()))
 	   .andExpect(status().isNotFound());
	}
	
	@Test
	void updateCustomerDetails_shouldReturnSuccessWhenUpdatedSuccessfully() throws Exception{
		
		Customer customer = new Customer();
		customer.setFirstName("Aryan");
		customer.setLastName("Menon");
		customer.setEmail("aryan.desc@gmail.com");
		customer.setStatus("ACTIVE");
		customer = customerRepository.save(customer);
		
		CustomerPatchRequestDTO request = new CustomerPatchRequestDTO();
		
		request.setPhoneNumber("+9715689741");
		
		String requestJson = objectMapper.writeValueAsString(request);
		
		mockMvc.perform(patch("/api/customers/{id}",customer.getCustomerId())
		.contentType(MediaType.APPLICATION_JSON)
		.content(requestJson))
		.andExpect(status().isOk())
		.andExpect(jsonPath("$.firstName").value("Aryan"))
		.andExpect(jsonPath("$.lastName").value("Menon"))
		.andExpect(jsonPath("$.email").value("aryan.desc@gmail.com"))
		.andExpect(jsonPath("$.phoneNumber").value("+9715689741"))
		.andExpect(jsonPath("$.status").value("ACTIVE"));
		
					
	}
	
	@Test
	void updateCustomerDetails_shouldReturnBadRequestWhenInvalidDetailsPassed() throws Exception{
		
		Customer customer = new Customer();
		customer.setFirstName("Aryan");
		customer.setLastName("Menon");
		customer.setEmail("aryan.desc@gmail.com");
		customer.setPhoneNumber("+9715687941");
		customer.setStatus("ACTIVE");
		customer = customerRepository.save(customer);
		
		CustomerPatchRequestDTO request = new CustomerPatchRequestDTO();
		
		request.setEmail("aryan.gmail.com");
		
		String requestJson = objectMapper.writeValueAsString(request);
		
		mockMvc.perform(patch("/api/customers/{id}",customer.getCustomerId())
				.contentType(MediaType.APPLICATION_JSON)
				.content(requestJson))
				.andExpect(status().isBadRequest());
		
		mockMvc.perform(get("/api/customers/{id}",customer.getCustomerId()))
		.andExpect(status().isOk())
		.andExpect(jsonPath("$.firstName").value("Aryan"))
		.andExpect(jsonPath("$.lastName").value("Menon"))
		.andExpect(jsonPath("$.email").value("aryan.desc@gmail.com"))
		.andExpect(jsonPath("$.phoneNumber").value("+9715687941"))
		.andExpect(jsonPath("$.status").value("ACTIVE"));
	}
	
	@Test
	void updateCustomerDetails_shouldReturnNotFoundWhenCustomerNotFound() throws Exception{
		
		CustomerPatchRequestDTO request = new CustomerPatchRequestDTO();
		
		request.setEmail("aryan@gmail.com");
		
		String requestJson = objectMapper.writeValueAsString(request);
		
		mockMvc.perform(patch("/api/customers/{id}",Long.MAX_VALUE)
				.contentType(MediaType.APPLICATION_JSON)
				.content(requestJson))
			.andExpect(status().isNotFound());
	}
	
	@Test
	void updateCustomerDetails_shouldReturnConflictWhenEmailAlreadyExists() throws Exception{
		
		Customer customer1 = new Customer();
		customer1.setFirstName("Aryan");
		customer1.setLastName("Menon");
		customer1.setEmail("aryan.desc@gmail.com");
		customer1.setPhoneNumber("+9715687941");
		customer1.setStatus("ACTIVE");
		customer1 = customerRepository.save(customer1);
		
		Customer customer2 = new Customer();
		customer2.setFirstName("Shyam");
		customer2.setLastName("Nair");
		customer2.setEmail("shyam@gmail.com");
		customer2.setPhoneNumber("+9715257941");
		customer2.setStatus("ACTIVE");
		customer2 = customerRepository.save(customer2);
		
		CustomerPatchRequestDTO request = new CustomerPatchRequestDTO();
		
		request.setEmail("aryan.desc@gmail.com");
		
		String requestJson = objectMapper.writeValueAsString(request);
		
		mockMvc.perform(patch("/api/customers/{id}",customer2.getCustomerId())
				.contentType(MediaType.APPLICATION_JSON)
				.content(requestJson))
			.andExpect(status().isConflict());
		
		mockMvc.perform(get("/api/customers/{id}",customer2.getCustomerId()))
		.andExpect(status().isOk())
			.andExpect(jsonPath("$.firstName").value("Shyam"))
			.andExpect(jsonPath("$.lastName").value("Nair"))
			.andExpect(jsonPath("$.email").value("shyam@gmail.com"))
			.andExpect(jsonPath("$.phoneNumber").value("+9715257941"))
			.andExpect(jsonPath("$.status").value("ACTIVE"));
	}
	@Test
	void updateCustomerDetails_shouldReturnSuccessWhenNodataSentAndNoChangeReflected() throws Exception{
		
		Customer customer = new Customer();
		customer.setFirstName("Aryan");
		customer.setLastName("Menon");
		customer.setEmail("aryan.desc@gmail.com");
		customer.setPhoneNumber("+9715687941");
		customer.setStatus("ACTIVE");
		customer = customerRepository.save(customer);
		
		CustomerPatchRequestDTO request = new CustomerPatchRequestDTO();
		
		String requestJson = objectMapper.writeValueAsString(request);
		
		mockMvc.perform(patch("/api/customers/{id}",customer.getCustomerId())
				.contentType(MediaType.APPLICATION_JSON)
				.content(requestJson))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.firstName").value("Aryan"))
			.andExpect(jsonPath("$.lastName").value("Menon"))
			.andExpect(jsonPath("$.email").value("aryan.desc@gmail.com"))
			.andExpect(jsonPath("$.phoneNumber").value("+9715687941"))
			.andExpect(jsonPath("$.status").value("ACTIVE"));
		
	}
}
