package com.fitness.activityservice.model;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * @Document(collection = "activities") Marks this class as a MongoDB document and specifies the collection name as activities.
 * @Data - Lombok annotation that generates getters, setters, toString(), equals(), and hashCode() methods automatically.
 * @Builder - Lombok annotation to enable the builder pattern for constructing instances.
 * @AllArgsConstructor - Lombok annotation to generate a constructor with all fields.
 * @NoArgsConstructor - Lombok annotation to generate a default constructor (no arguments).
 * @Id Marks the field as the primary key of the document (_id in MongoDB).
 * @Field("metrics") Maps the additionalMetrics field in Java to the metrics field in MongoDB.
 * @CreatedDate Automatically sets this field to the creation timestamp when the document is first saved (MongoDB auditing).
 * @LastModifiedDate Automatically updates this field whenever the document is updated (MongoDB auditing).
 *
 **/
@Document(collection = "activities")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Activity {
    @Id
    private String id;
    private String userId;
    private ActivityType type;
    private Integer duration;
    private Integer caloriesBurned;
    private LocalDateTime startTime;

    @Field("metrics")
    private Map<String, Object> additionalMetrics;

    @CreatedDate
    private LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updatedAt;
}
