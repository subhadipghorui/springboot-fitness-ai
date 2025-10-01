package com.fitness.activityservice.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    /**
     * @Bean
     * Spring Framework
     * Declares that a method produces a bean to be managed by the Spring container. So it can be deps inject by springboot and used by all app
     * java @Bean public RestTemplate restTemplate() { return new RestTemplate(); }
     *
     * @LoadBalanced
     * Spring Cloud (Ribbon in older versions, Spring Cloud LoadBalancer in newer versions)
     * Marks a RestTemplate or WebClient as load-balanced. Allows calling services by service ID instead of a fixed URL. (ID is coming from eureka server proxy server)
     * @return webClient instance
     */
    @Bean
    @LoadBalanced
    public WebClient.Builder webClientBuilder() {
        // Returning a instance
        return WebClient.builder();
    }

    /**
     * Contructor Deps Inj (Spring inject above bean here)
     * @param webClientBuilder
     */
    @Bean
    public WebClient userServiceWebClient(WebClient.Builder webClientBuilder) {
        // Returning a instance
        return webClientBuilder.baseUrl("http://USER-SERVICE").build();
    }
}
