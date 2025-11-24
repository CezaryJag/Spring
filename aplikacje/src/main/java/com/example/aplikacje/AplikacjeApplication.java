package com.example.aplikacje;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"com.example.aplikacje", "controller", "entity"})
public class AplikacjeApplication {
	public static void main(String[] args) {
		SpringApplication.run(AplikacjeApplication.class, args);
	}
}