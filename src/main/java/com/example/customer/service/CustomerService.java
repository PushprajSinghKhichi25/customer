package com.example.customer.service;

import com.example.customer.model.Customer;
import com.example.customer.repository.CustomerRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private static final Logger logger =
            LoggerFactory.getLogger(CustomerService.class);

    private final CustomerRepository repo;

    public CustomerService(CustomerRepository repo) {
        this.repo = repo;
    }

    public Customer create(Customer customer) {
        logger.info("Creating customer {}", customer.getEmail());
        return repo.save(customer);
    }

    public List<Customer> getAll() {
        logger.info("Fetching all customers");
        return repo.findAll();
    }

    public Customer getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    public Customer update(Long id, Customer updated) {
        Customer c = getById(id);
        logger.info("Updating customer id={}", id);

        c.setName(updated.getName());
        c.setEmail(updated.getEmail());
        c.setPhone(updated.getPhone());
        c.setPlace(updated.getPlace());

        return repo.save(c);
    }

    public void delete(Long id) {
        logger.warn("Deleting customer id={}", id);
        repo.deleteById(id);
    }
}
