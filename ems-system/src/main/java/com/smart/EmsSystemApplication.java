package com.smart;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.smart", "securityConfig"})
public class EmsSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmsSystemApplication.class, args);
	}

}
