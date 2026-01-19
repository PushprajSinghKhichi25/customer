package com.example.customer.exception;

import com.example.customer.controller.CustomerController;
import com.example.customer.model.Customer;
import com.example.customer.service.CustomerService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = CustomerController.class)
class GlobalExceptionHandlerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CustomerService customerService;

    @Autowired
    private ObjectMapper objectMapper;

    private Customer invalidCustomer() {
        Customer c = new Customer();
        c.setName("");                 // invalid
        c.setEmail("invalid-email");   // invalid
        c.setPhone("");               // invalid
        c.setPlace("");               // invalid
        c.setPassword("");            // invalid
        return c;
    }

    @Test
    void shouldReturnValidationErrors() throws Exception {

        mockMvc.perform(post("/customers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidCustomer())))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.name").exists())
                .andExpect(jsonPath("$.email").exists())
                .andExpect(jsonPath("$.password").exists());
    }

    @Test
    void shouldHandleRuntimeException() throws Exception {

        Mockito.when(customerService.create(Mockito.any()))
                .thenThrow(new RuntimeException("Something went wrong"));

        Customer validCustomer = new Customer();
        validCustomer.setName("John");
        validCustomer.setEmail("john@example.com");
        validCustomer.setPassword("secret123");
        validCustomer.setPhone("1234567890");
        validCustomer.setPlace("NY");

        mockMvc.perform(post("/customers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(validCustomer)))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Something went wrong"));
    }
}
