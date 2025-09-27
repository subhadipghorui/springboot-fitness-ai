package com.fitness.userservice.utils;

import com.fitness.userservice.dto.GlobalErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;


/**
 * @ControllerAdvice Marks a class as a global exception handler or advice for controllers. Allows you to define cross-cutting concerns like exception handling, data binding, or model attributes for all controllers.	Use on a class that handles exceptions or performs tasks across multiple controllers.
 * @ExceptionHandler Marks a method inside a controller or @ControllerAdvice class to handle specific exceptions thrown in controllers.	Use on methods to catch exceptions and return appropriate responses (e.g., HTTP status and error body).
 */
@ControllerAdvice
public class GlobalExceptionHandler {
    // Validation errors (400)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<GlobalErrorResponse> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> fieldErrors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
                fieldErrors.put(error.getField(), error.getDefaultMessage())
        );

        GlobalErrorResponse response = new GlobalErrorResponse(
                "error",
                HttpStatus.BAD_REQUEST.value(),
                "There is something wrong",
                fieldErrors
        );

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    // Handle ALL other exceptions (500)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<GlobalErrorResponse> handleGenericException(Exception ex) {
        GlobalErrorResponse response = new GlobalErrorResponse(
                "error",
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Internal server error occurred",
                Collections.singletonMap("error", ex.getMessage())
        );

        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
