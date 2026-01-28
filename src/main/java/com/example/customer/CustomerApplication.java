package com.example.customer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CustomerApplication {

	public static void main(String[] args) {
		// SpringApplication.run creates a container that will contain all objects of our projects.
		SpringApplication.run(CustomerApplication.class, args);
	}

}
