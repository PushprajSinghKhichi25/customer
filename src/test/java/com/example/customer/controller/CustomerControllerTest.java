package com.example.customer.controller;

import com.example.customer.model.Customer;
import com.example.customer.service.CustomerService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

// Loads only the Web layer
@WebMvcTest(CustomerController.class)
// Provides mocked CustomerService bean.
@Import(CustomerControllerTest.TestConfig.class)
class CustomerControllerTest {
    // Acts like a browser calling your APIs. No server is started.
    @Autowired
    private MockMvc mockMvc;
    // Converts Java objects into JSON strings
    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private CustomerService customerService;



    static class TestConfig {
        @Bean
        CustomerService customerService() {
            return Mockito.mock(CustomerService.class);
        }
    }

   // Creates reusable dummy customer data

    private Customer sampleCustomer() {
        Customer c = new Customer();
        c.setId(1L);
        c.setName("John Doe");              // NOT blank
        c.setEmail("john@example.com");
        c.setPassword("Secret@123");
        c.setPhone("9876543210");           // NOT blank
        c.setPlace("New York");             // NOT blank
        return c;
    }




    @Test
    void createCustomer() throws Exception {
        when(customerService.create(any(Customer.class)))
                .thenReturn(sampleCustomer());
        // Sends HTTP POST request to /customers.
        mockMvc.perform(post("/customers")
                // Sets request type to JSON
                        .contentType(MediaType.APPLICATION_JSON)

                        .content(objectMapper.writeValueAsString(sampleCustomer())))
                // Expects HTTP 200
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("John Doe"))
                .andExpect(jsonPath("$.email").value("john@example.com"));
    }



    @Test
    void getAllCustomers() throws Exception {
        when(customerService.getAll())
                .thenReturn(List.of(sampleCustomer()));

        mockMvc.perform(get("/customers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].email").value("john@example.com"));
    }



    @Test
    void getCustomerById() throws Exception {
        when(customerService.getById(1L))
                .thenReturn(sampleCustomer());

        mockMvc.perform(get("/customers/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("John Doe"));
    }



    @Test
    void updateCustomer() throws Exception {
        Customer updated = sampleCustomer();
        updated.setName("Jane Doe");   // still valid

        when(customerService.update(eq(1L), any(Customer.class)))
                .thenReturn(updated);

        mockMvc.perform(put("/customers/{id}", 1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updated)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Jane Doe"));
    }




    @Test
    void deleteCustomer() throws Exception {
        mockMvc.perform(delete("/customers/{id}", 1L))
                .andExpect(status().isOk());
    }
}
// This controller test isolates the web layer using @WebMvcTest, mocks dependencies explicitly via @Bean instead of deprecated @MockBean, and validates request handling,
// response structure, and HTTP behavior using MockMvc.
// Verifies APIs don’t break