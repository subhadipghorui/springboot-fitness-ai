package com.fitness.activityservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @SpringBootApplication
 *
 * Marks the main class of a Spring Boot application. It enables auto-configuration, component scanning, and configuration properties.
 * It is a meta-annotation that combines three annotations:
 * • @Configuration – marks the class as a source of bean definitions.
 * • @EnableAutoConfiguration – enables Spring Boot’s auto-configuration mechanism.
 * • @ComponentScan – automatically scans for components (controllers, services, repositories) in the same package and sub-packages.
 */
@SpringBootApplication
public class ActivityserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ActivityserviceApplication.class, args);
	}

}
