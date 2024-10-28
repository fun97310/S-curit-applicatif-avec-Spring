package com.example.secutraining;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.secutraining.entities.DemoEntity;
import com.example.secutraining.repositories.DemoRepository;

@SpringBootApplication
public class SecutrainingApplication {

	public static void main(String[] args) {
		System.setProperty("spring.profiles.active", "dev");
		SpringApplication.run(SecutrainingApplication.class, args);
	}

	@Bean
	CommandLineRunner commandLineRunner(DemoRepository demoRepository) {
		return args -> {
			demoRepository.save(new DemoEntity("Tacos"));
		};
	}

}
