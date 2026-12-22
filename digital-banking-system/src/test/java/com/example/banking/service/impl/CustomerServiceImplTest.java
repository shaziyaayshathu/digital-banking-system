package com.example.banking.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.banking.dto.CustomerCreateRequestDTO;
import com.example.banking.dto.CustomerPatchRequestDTO;
import com.example.banking.dto.CustomerResponseDTO;
import com.example.banking.entity.Customer;
import com.example.banking.exception.CustomerNotFoundException;
import com.example.banking.exception.DuplicateEmailException;
import com.example.banking.repository.CustomerRepository;

@ExtendWith(MockitoExtension.class)
public class CustomerServiceImplTest {
	
	 	@Mock
	    private CustomerRepository repository;

	    @InjectMocks
	    private CustomerServiceImpl customerService;
	    
	    
	    
	    @Test
	    void createCustomerSuccessTest() {

	        // Arrange
	        CustomerCreateRequestDTO request =
	                new CustomerCreateRequestDTO(
	                        "Aisha",
	                        "Khan",
	                        "aisha@example.com",
	                        "0501234567",
	                        "ACTIVE"
	                );

	        when(repository.existsByEmail("aisha@example.com"))
	                .thenReturn(false);

	        when(repository.save(any(Customer.class)))
	                .thenAnswer(invocation -> invocation.getArgument(0));

	        // Act
	        CustomerResponseDTO response = customerService.createCustomer(request);

	        // Assert
	        assertEquals("Aisha", response.getFirstName());
	        assertEquals("Khan", response.getLastName());
	        assertEquals("aisha@example.com", response.getEmail());
	        
	        verify(repository).existsByEmail("aisha@example.com");
	        verify(repository).save(any(Customer.class));
	    }
	    
	    @Test
	    void createCustomerDuplicateEmailTest() {

	        // Arrange
	        CustomerCreateRequestDTO request =
	                new CustomerCreateRequestDTO(
	                        "Aisha",
	                        "Khan",
	                        "aisha@example.com",
	                        "0501234567",
	                        "ACTIVE"
	                );

	        when(repository.existsByEmail("aisha@example.com"))
	                .thenReturn(true);

	        // Act & Assert
	        assertThrows(
	                DuplicateEmailException.class,
	                () -> customerService.createCustomer(request)
	        );

	        verify(repository, never()).save(any(Customer.class));
	    }
	    
	    @Test
	    void getCustomerByIdSuccessTest() {
	    	
	    	//Arrange
	    	
	    	Customer customer = new Customer();
	    	
	    	customer.setFirstName("fname");
	    	customer.setLastName("lname");
	    	customer.setEmail("email@gmail.com");
	    	customer.setPhoneNumber("502463895");
	    	customer.setStatus("Active");
	    	
	    	when(repository.findById(1L))
	    	.thenReturn(Optional.of(customer));
	    	
	    	// Act
	    	CustomerResponseDTO response = customerService.getCustomerById(1L);

	    	// Assert
	    	assertEquals("fname", response.getFirstName());
	    	assertEquals("lname", response.getLastName());
	    	assertEquals("email@gmail.com", response.getEmail());
	    	assertEquals("502463895", response.getPhoneNumber());
	    	assertEquals("Active", response.getStatus());
	    }
	    
	    @Test
	    void getCustomerByIdNotFoundTest() {

	        // Arrange
	        when(repository.findById(1L))
	                .thenReturn(Optional.empty());

	        // Act & Assert
	        assertThrows(
	                CustomerNotFoundException.class,
	                () -> customerService.getCustomerById(1L)
	        );

	        // Verify
	        verify(repository).findById(1L);
	    }
	    
	    @Test
	    void createCustomer_shouldReturnCustomerResponse_whenEmailIsNew() {
	    	
	    	//Arrange
	    	
	    	CustomerCreateRequestDTO customer = new CustomerCreateRequestDTO("Sam","Thomas","sam@gmail.com","00971568796587","Active");
	    	
	    	when(repository.existsByEmail(customer.getEmail()))
	    	.thenReturn(false);
	    	
	    	when(repository.save(any(Customer.class)))
	    	.thenAnswer(invocation->invocation.getArgument(0));
	    	
	    	//Act 
	    	
	    	CustomerResponseDTO response = customerService.createCustomer(customer);
	    		    	
	    	//Assert
	    	
	    	assertEquals(customer.getFirstName(), response.getFirstName());
	    	assertEquals(customer.getLastName(), response.getLastName());
	    	assertEquals(customer.getEmail(), response.getEmail());
	    	assertEquals(customer.getPhoneNumber(), response.getPhoneNumber());
	    	assertEquals(customer.getStatus(), response.getStatus());
	    	
	    	verify(repository).existsByEmail(customer.getEmail());
	    	verify(repository).save(any(Customer.class));
	    	
	    }
	    
	    @Test
	    void createCustomer_shouldThrowException_whenEmailAlreadyExists(){
	    	
	    	
	    	//Arrange
	    	
	    	CustomerCreateRequestDTO customer = new CustomerCreateRequestDTO("Rani", "James", "rani@gmail.com", "568974123", "Active");
	    	
	    	when(repository.existsByEmail(customer.getEmail()))
	    	.thenReturn(true);
	    	
	    	assertThrows(DuplicateEmailException.class, ()->customerService.createCustomer(customer));
	    	
	    	
	    	verify(repository).existsByEmail(customer.getEmail());
	    	verify(repository,never()).save(any(Customer.class));
	    }
	    
	    @Test
	    void deleteCustomerById_shouldFindAndDeleteCustomerById(){
	    	
	    	// Arrange
	    	
	    	Customer customer = new Customer();
	    	
	    	when(repository.findById(123L))
	    	.thenReturn(Optional.of(customer));
	    	
	    	//Act & Assert
	    	
	    	customerService.deleteCustomerById(123L);
	    	
	    	verify(repository).findById(123L);
	    	verify(repository).delete(customer);
	    	
	    	
	    }
	    @Test
	    void deleteCustomerById_shouldThrowExceptionWhenCustomerNotFound(){
	    	
	    	// Arrange
	    	
	    	when(repository.findById(123L))
	    	.thenReturn(Optional.empty());
	    	
	    	//Act & Assert
	    	
	    	assertThrows(CustomerNotFoundException.class, ()->customerService.deleteCustomerById(123L));
	    	verify(repository).findById(123L);
	    	verify(repository,never()).delete(any(Customer.class));
	    	
	    	
	    }
	    
	    @Test
	    void updateCustomer_shouldUpdateCustomerSuccessfully(){
	    	
	    	// Arrange
	    	
	    	CustomerCreateRequestDTO request = new CustomerCreateRequestDTO("Rani", "James", "rani@gmail.com", "568974123", "Active");
	    	
	    	Customer customer = new Customer();
	    	
	    	when(repository.findById(123L))
	    	.thenReturn(Optional.of(customer));
	    	
	    	when(repository.existsByEmailAndCustomerIdNot(request.getEmail(),123L))
	    	.thenReturn(false);
	    	
	    	when(repository.save(any(Customer.class)))
	        .thenAnswer(invocation -> invocation.getArgument(0));
	    	
	    	
	    	CustomerResponseDTO response = customerService.updateCustomer(request, 123L);
	    	
	    	assertEquals(request.getFirstName(), response.getFirstName());
	    	assertEquals(request.getLastName(), response.getLastName());
	    	assertEquals(request.getEmail(), response.getEmail());
	    	assertEquals(request.getPhoneNumber(), response.getPhoneNumber());
	    	assertEquals(request.getStatus(), response.getStatus());
	    	
	    	verify(repository).findById(123L);
	    	verify(repository).existsByEmailAndCustomerIdNot(request.getEmail(), 123L);
	    	verify(repository).save(customer);
	    	
	    	
	    }
	    
	    @Test
	    void updateCustomer_shouldThrowCustomerNotFoundExceptionWhenNotFound(){
	    	
	    	// Arrange
	    	
	    	CustomerCreateRequestDTO request = new CustomerCreateRequestDTO("Rani", "James", "rani@gmail.com", "568974123", "Active");
	    	
	    	
	    	when(repository.findById(123L))
	    	.thenReturn(Optional.empty());
	    	
	    	assertThrows(CustomerNotFoundException.class, ()->customerService.updateCustomer(request, 123L));
	    		    	
	    	verify(repository).findById(123L);
	    	verify(repository, never())
	        .existsByEmailAndCustomerIdNot(request.getEmail(), 123L);
	    	verify(repository,never()).save(any(Customer.class));
	    	
	    	
	    }
	    
	    @Test
	    void updateCustomer_shouldThrowDuplicateEmailExceptionWhenAlreadyExists(){
	    	
	    	// Arrange
	    	
	    	CustomerCreateRequestDTO request = new CustomerCreateRequestDTO("Rani", "James", "rani@gmail.com", "568974123", "Active");
	    	
	    	Customer customer = new Customer();
	    	when(repository.findById(123L))
	    	.thenReturn(Optional.of(customer));
	    	when(repository.existsByEmailAndCustomerIdNot(request.getEmail(), 123L))
	    	.thenReturn(true);
	    	
	    	assertThrows(DuplicateEmailException.class, ()->customerService.updateCustomer(request, 123L));
	    		    	
	    	verify(repository).findById(123L);
	    	verify(repository)
	        .existsByEmailAndCustomerIdNot(request.getEmail(), 123L);
	    	verify(repository,never()).save(any(Customer.class));
	    	
	    	
	    }
	    
	    @Test
	    void updateCustomerDetails__shouldThrowCustomerNotFoundExceptionWhenNotFound(){
	    	
	    	//Arrange
	    	
	    	CustomerPatchRequestDTO request = new CustomerPatchRequestDTO();
	    	
	    	when(repository.findById(123L))
	    	.thenReturn(Optional.empty());
	    	
	    	assertThrows(CustomerNotFoundException.class,()-> customerService.updateCustomerDetails(request, 123L));
	    	
	    	verify(repository).findById(123L);
	    	verify(repository,never()).save(any(Customer.class));
	    	verify(repository,never()).existsByEmailAndCustomerIdNot(anyString(), anyLong());
	    	
	    }
	    
	    @Test
	    void updateCustomerDetails__shouldUpdateCustomerDetailsSuccessfully(){
	    	
	    	//Arrange
	    	
	    	CustomerPatchRequestDTO request = new CustomerPatchRequestDTO();
	    	request.setFirstName("Amala");
	    	request.setLastName("Paul");
	    	request.setEmail("amala@gmail.com");
	    	Customer customer = new Customer();
	    	
	    	when(repository.findById(123L))
	    	.thenReturn(Optional.of(customer));
	    	
	    	when(repository.existsByEmailAndCustomerIdNot(request.getEmail(), 123L))
	    	.thenReturn(false);
	    	
	    	when(repository.save(any(Customer.class)))
	    	.thenAnswer(invocation->invocation.getArgument(0));
	    	
	    	CustomerResponseDTO response = customerService.updateCustomerDetails(request, 123L);
	    	
	    	assertEquals(response.getFirstName(), request.getFirstName());
	    	assertEquals(response.getLastName(), request.getLastName());
	    	
	    	verify(repository).findById(123L);
	    	verify(repository).save(any(Customer.class));
	    	verify(repository).existsByEmailAndCustomerIdNot(request.getEmail(),123L);
	    	
	    	
	    }
	    
	    @Test
	    void updateCustomerDetails__shouldThrowDuplicateEmailExceptionWhenEmailAlreadyExists(){
	    	
	    	//Arrange
	    	
	    	CustomerPatchRequestDTO request = new CustomerPatchRequestDTO();
	    	request.setFirstName("Amala");
	    	request.setLastName("Paul");
	    	request.setEmail("amala@gmail.com");
	    	Customer customer = new Customer();
	    	
	    	when(repository.findById(123L))
	    	.thenReturn(Optional.of(customer));
	    	
	    	when(repository.existsByEmailAndCustomerIdNot(request.getEmail(), 123L))
	    	.thenReturn(true);
	    	
	    	assertThrows(DuplicateEmailException.class, ()->customerService.updateCustomerDetails(request, 123L));
	    	
	    	verify(repository).findById(123L);
	    	verify(repository,never()).save(any(Customer.class));
	    	verify(repository).existsByEmailAndCustomerIdNot(request.getEmail(),123L);
	    	
	    	
	    }
	    
	    @Test
	    void updateCustomerDetails__shouldNotCallexistsByEmailAndIdWhenEmailNotPresent(){
	    	
	    	//Arrange
	    	
	    	CustomerPatchRequestDTO request = new CustomerPatchRequestDTO();
	    	request.setFirstName("Amala");
	    	request.setLastName("Paul");
	    	
	    	Customer customer = new Customer();
	    	
	    	when(repository.findById(123L))
	    	.thenReturn(Optional.of(customer));
	    	
	    	when(repository.save(any(Customer.class)))
	    	.thenAnswer(invocation -> invocation.getArgument(0));
	    	
	    	CustomerResponseDTO response = customerService.updateCustomerDetails(request, 123L);
	    	
	    	assertEquals(response.getFirstName(), request.getFirstName());
	    	assertEquals(response.getLastName(), request.getLastName());
	    	
	    	verify(repository).findById(123L);
	    	verify(repository).save(any(Customer.class));
	    	verify(repository,never()).existsByEmailAndCustomerIdNot(request.getEmail(),123L);
	    	
	    	
	    }
	    
}
