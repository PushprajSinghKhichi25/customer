package com.example.customer.repository;

import com.example.customer.model.Customer;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class CustomerRepositoryTest {

    @Autowired
    private CustomerRepository customerRepository;

    private Customer sampleCustomer() {
        Customer c = new Customer();
        c.setName("John Doe");
        c.setEmail("john@example.com");
        c.setPassword("secret123");
        c.setPhone("9876543210");
        c.setPlace("New York");
        return c;
    }

    @Test
    void saveCustomer_shouldPersistData() {
        Customer saved = customerRepository.save(sampleCustomer());

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getName()).isEqualTo("John Doe");
    }

    @Test
    void findById_shouldReturnCustomer() {
        Customer saved = customerRepository.save(sampleCustomer());

        Optional<Customer> found = customerRepository.findById(saved.getId());

        assertThat(found).isPresent();
        assertThat(found.get().getEmail()).isEqualTo("john@example.com");
    }

    @Test
    void deleteById_shouldRemoveCustomer() {
        Customer saved = customerRepository.save(sampleCustomer());

        customerRepository.deleteById(saved.getId());

        Optional<Customer> deleted = customerRepository.findById(saved.getId());
        assertThat(deleted).isEmpty();
    }
}
