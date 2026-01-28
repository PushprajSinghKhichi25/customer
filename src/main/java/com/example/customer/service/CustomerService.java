package com.example.customer.service;

import com.example.customer.model.Customer;
import com.example.customer.repository.CustomerRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

// similar to @component. Its just we are writing it for clarity.
@Service
public class CustomerService {

    private static final Logger logger =
            LoggerFactory.getLogger(CustomerService.class);
    // injection  of repository
    private final CustomerRepository repo;
    // constructor injection
    public CustomerService(CustomerRepository repo) {
        this.repo = repo;
    }
    // we are not injecting customer because its data object , it creates new
    // instances per request and we use injection when it has behavior. rather we import it.
    public Customer create(Customer customer) {
        logger.info("Creating customer {}", customer.getEmail());
        // because return type was customer. .save is in interface jpa.
        return repo.save(customer);
    }

    public List<Customer> getAll() {
        logger.info("Fetching all customers");
        return repo.findAll();
    }

    public Customer getById(Long id) {
        // return type is optional <customer>
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }
    // updated → holds the new values coming from the request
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
