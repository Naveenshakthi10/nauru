package com.nauru.vehicle;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
@ComponentScan("com.nauru.vehicle")
public class VehicleApplication{
	public static void main(String[] args) {
		SpringApplication.run(VehicleApplication.class, args);
	}
	
	
}
