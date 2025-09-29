package com.fitness.eureka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/**
 * @EnableEurekaServer
 * Marks a Spring Boot application as a Netflix Eureka Server. Eureka is a service registry that allows microservices to register themselves and discover other services.
 * Place on the main application class to turn your Spring Boot app into a Eureka server.
 *
 */
@SpringBootApplication
@EnableEurekaServer
public class EurekaApplication {

	public static void main(String[] args) {
		SpringApplication.run(EurekaApplication.class, args);
	}

}
