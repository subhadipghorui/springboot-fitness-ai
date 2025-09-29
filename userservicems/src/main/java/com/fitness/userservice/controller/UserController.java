package com.fitness.userservice.controller;

import com.fitness.userservice.dto.RegisterRequest;
import com.fitness.userservice.dto.UserResponse;
import com.fitness.userservice.models.User;
import com.fitness.userservice.service.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * @RestController Marks the class as a Spring MVC controller where all methods return JSON or other serialized objects instead of views. Equivalent to @Controller + @ResponseBody. Used for REST APIs.
 * @RequestMapping("/api/users") Sets the base URL path for all endpoints in this controller. For example, a @GetMapping("/all") method would be accessible at /api/users/all.
 * @AllArgsConstructor Lombok annotation that generates a constructor with one parameter for each field. Useful for constructor-based dependency injection without manually writing the constructor.
 *
 */
@RestController
@RequestMapping("/api/users")
@AllArgsConstructor
public class UserController {
    private UserService userService;

    /**
     * @PathVariable - Get data from path variable
     *
     */
    @GetMapping("/{userId}")
    public ResponseEntity<UserResponse> getUserProfile(@PathVariable String userId){
        return ResponseEntity.ok(userService.getUserProfile(userId));
    }

    /**
     * @Valid - Need to check validation definition Request object
     * @RequestBody - get data from post request body
     */
    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterRequest request){
        return ResponseEntity.ok(userService.register(request));
    }

    @GetMapping("/{userId}/validate")
    public ResponseEntity<Boolean> validateUser(@PathVariable String userId){
        return ResponseEntity.ok(userService.existByUserId(userId));
    }


}
