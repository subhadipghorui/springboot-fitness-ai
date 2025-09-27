package com.fitness.activityservice.config;


import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

/**
 * @Configuration - Java will pick up during context loading
 * @EnableMongoAuditing - Auto createdAt and updatedAt
 *
 *  Activate below annotaion in model
 *     @CreatedDate
 *     private LocalDateTime createdAt;
 *
 *     @LastModifiedDate
 *     private LocalDateTime updatedAt;
 *
 */
@Configuration
@EnableMongoAuditing
public class MongoConfig {
}
