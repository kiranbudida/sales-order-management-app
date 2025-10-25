package com.example.sales_order;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
@OpenAPIDefinition(
		info = @Info(
				title = "Sales Order API",
				version = "1.0",
				description = "API documentation for Sales Order and Catalog Item management"
		)
)
@SpringBootApplication
public class SalesOrderApplication {

	public static void main(String[] args) {
		SpringApplication.run(SalesOrderApplication.class, args);
	}

}
