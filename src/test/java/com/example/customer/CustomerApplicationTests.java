package com.example.customer;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class CustomerApplicationTests {

	@Test
	void contextLoads() {
	}
	@Test
	void mainMethodRunWithoutException(){
		assertDoesNotThrow(() -> CustomerApplication.main(new String[]{}),
				"Main method should run without exception");
	}
}
