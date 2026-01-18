package com.example.customer.service;

import com.example.customer.model.Customer;
import com.example.customer.repository.CustomerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
// Automatically initializes mocks before each test
@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {
    // Creates a fake (mock) implementation of CustomerRepository. No real database calls happen. You control what this mock returns using when(...)
    @Mock
    private CustomerRepository customerRepository;
    // Creates a real CustomerService. Injects the mocked CustomerRepository into it.
    @InjectMocks
    private CustomerService customerService;
    // object
    private Customer customer;
    // runs before every test
    @BeforeEach
    void setUp() {
        // sample that test can reuse
        customer = new Customer();
        customer.setId(1L);
        customer.setName("John Doe");
        customer.setEmail("john@example.com");
        customer.setPhone("1234567890");
        customer.setPlace("New York");
    }

    @Test
    void createCustomer() {
        // When save(customer) is called on customerRepository, return this same customer object.
        // Mockito intercepts the call to save(customer).Matches it with this when(...).Returns the configured response
        when(customerRepository.save(customer)).thenReturn(customer);

        Customer saved = customerService.create(customer);
        // Ensures the service returned something. Confirms save() was successfully invoked
        assertNotNull(saved);
        assertEquals("john@example.com", saved.getEmail());
        // no duplicate saves.
        verify(customerRepository, times(1)).save(customer);
        // This test ensures that CustomerService.create() correctly saves a customer using the repository and returns the saved object, without touching the database.
    }


    @Test
    void getAllCustomers() {
        when(customerRepository.findAll()).thenReturn(List.of(customer));

        List<Customer> customers = customerService.getAll();

        assertEquals(1, customers.size());
        verify(customerRepository, times(1)).findAll();
    }

    @Test
    void getCustomerById_Success() {
        when(customerRepository.findById(1L))
                .thenReturn(Optional.of(customer));

        Customer found = customerService.getById(1L);

        assertEquals("John Doe", found.getName());
        verify(customerRepository).findById(1L);
    }

    @Test
    void getCustomerById_NotFound() {
        when(customerRepository.findById(1L))
                .thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(
                RuntimeException.class,
                () -> customerService.getById(1L)
        );

        assertEquals("Customer not found", ex.getMessage());
    }

    @Test
    void updateCustomer() {
        Customer updated = new Customer();
        updated.setName("Jane Doe");
        updated.setEmail("jane@example.com");
        updated.setPhone("9999999999");
        updated.setPlace("Chicago");

        when(customerRepository.findById(1L))
                .thenReturn(Optional.of(customer));
        when(customerRepository.save(any(Customer.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Customer result = customerService.update(1L, updated);

        assertEquals("Jane Doe", result.getName());
        assertEquals("jane@example.com", result.getEmail());
        assertEquals("Chicago", result.getPlace());

        verify(customerRepository).findById(1L);
        verify(customerRepository).save(customer);
    }

    @Test
    void deleteCustomer() {
        doNothing().when(customerRepository).deleteById(1L);

        customerService.delete(1L);

        verify(customerRepository, times(1)).deleteById(1L);
    }
}
