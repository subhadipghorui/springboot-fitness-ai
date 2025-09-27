package com.fitness.userservice.dto;


import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Map;

/**
 *
 * @Data
 * Generates boilerplate code automatically: getters, setters, toString(), equals(), hashCode(), and a required-args constructor.
 *
 * @AllArgsConstructor
 * Generates a constructor with one parameter for each field in the class.
 */

@Data
@AllArgsConstructor
public class GlobalErrorResponse {

    private String status;
    private int code;
    private String message;
    private Map<String, String> errors;

//    public GlobalErrorResponse(String status, int code, String message, Map<String, String> errors) {
//        this.status = status;
//        this.code = code;
//        this.message = message;
//        this.errors = errors;
//    }

}
