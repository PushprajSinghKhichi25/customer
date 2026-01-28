package com.example.customer.controller;

import com.example.customer.model.Customer;
import com.example.customer.service.CustomerService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.List;
// controller and responsebody
// Automatically converts Java objects to JSON responses.
@RestController
// Defines the base URL for all endpoints in this controller.
@RequestMapping("/customers")
// Enables CORS (Cross-Origin Resource Sharing). Allows requests from any frontend (React, Angular, etc.).
@CrossOrigin(origins = "*")
public class CustomerController {

    private static final Logger logger =
            LoggerFactory.getLogger(CustomerController.class);
    // injection of service in controller for accessing it.
    private final CustomerService service;
    // constructor injection. Avoids use of @Autowired.
    public CustomerController(CustomerService service) {
        this.service = service;
    }
    // Maps HTTP POST requests to /customers.
    @PostMapping
    // @RequestBody → Reads JSON body and converts to Customer(java object).
    // @valid-> check the object against validation constraints like notnull etc.
    public Customer create(@Valid @RequestBody Customer customer) {
        // Logger is an interface, not a class. So logger can access all methods declared in the Logger interface.
        // info() is defined in the SLF4J Logger interface.
        logger.info("Create request received");
        return service.create(customer);
    }

    @GetMapping
    public List<Customer> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    // no requestbody because Other methods (getById, delete, etc.) do not send data in the body — they send it in the URL.
    // eg URL path ->/customers/5, Request body ->{ "name": "Amit" }
    public Customer getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // @pathvariable-> to extract dynamic values from url path of incoming http request.
    @PutMapping("/{id}")
    public Customer update(@PathVariable Long id,
                           @Valid @RequestBody Customer customer) {
        return service.update(id, customer);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
