package com.fitness.activityservice.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * @Data - Lombok annotation that generates getters, setters, toString(), equals(), and hashCode() methods automatically.
 *
 **/

@Data
public class ActivityRequest {
    private String userId;
    private com.fitness.activityservice.model.ActivityType type;
    private Integer duration;
    private Integer caloriesBurned;
    private LocalDateTime startTime;
    private Map<String, Object> additionalMetrics;
}
