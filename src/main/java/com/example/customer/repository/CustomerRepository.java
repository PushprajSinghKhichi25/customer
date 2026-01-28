package com.example.customer.repository;

import com.example.customer.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
// i want this new interface to inherit all standard db methods like .save, .findAll etc defined in jparepo.
public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
// database h2, connection between db and spring-> h2 driver
// normally we dont make class we make interface.
