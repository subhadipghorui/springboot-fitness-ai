package com.fitness.activityservice.controller;

import com.fitness.activityservice.dto.ActivityRequest;
import com.fitness.activityservice.dto.ActivityResponse;
import com.fitness.activityservice.service.ActivityService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @RestController Marks the class as a Spring MVC controller where every method returns a domain object (instead of a view). It’s equivalent to @Controller + @ResponseBody. This is commonly used for REST APIs.
 * @RequestMapping("/api/activities") Maps HTTP requests to the /api/activities path. All endpoints in this controller will be prefixed with this URL. For example, a method annotated with @GetMapping("/all") would be available at /api/activities/all.
 * @AllArgsConstructor Lombok annotation that generates a constructor with 1 parameter for each field in the class. Useful for dependency injection via constructor without manually writing the constructor.
 */

@RestController
@RequestMapping("/api/activities")
@AllArgsConstructor
public class ActivityController {
    private ActivityService activityService;


    @PostMapping
    public ResponseEntity<ActivityResponse> trackActivity(@RequestBody ActivityRequest request,  @RequestHeader("X-User-ID") String userId){
        if (userId != null) {
            request.setUserId(userId);
        }
        return ResponseEntity.ok(activityService.trackActivity(request));
    }

    @GetMapping
    public ResponseEntity<List<ActivityResponse>> getUserActivities(@RequestHeader("X-User-ID") String userId) {
        return ResponseEntity.ok(activityService.getUserActivities(userId));
    }

}
