package com.ecommerce.project.exceptions;

import com.ecommerce.project.payload.APIResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

// Global exception handler for REST APIs.
// Ensures consistent and user-friendly error responses.
@RestControllerAdvice
public class MyGlobalExceptionHandler {

    // Handles validation errors when @Valid fails.
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> myMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        Map<String, String> response = new HashMap<>();

        // Loop through all validation errors
        e.getBindingResult().getAllErrors().forEach(err -> {
            String fieldName = ((FieldError)(err)).getField();          // Field that failed validation
            String message = ((FieldError)(err)).getDefaultMessage();   // Custom or default validation message
            response.put(fieldName, message);
        });

        return new ResponseEntity<Map<String, String>> (response, HttpStatus.BAD_REQUEST);
    }

    // Handles resource not found errors.
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<APIResponse> myResourceNotFoundException(ResourceNotFoundException e) {
        String message = e.getMessage(); // Message from thrown exception
        APIResponse apiResponse = new APIResponse(message, false);
        return new ResponseEntity<>(apiResponse, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(APIException.class) // Spring catches any APIException thrown in the app.
    public ResponseEntity<APIResponse> myAPIException(APIException e) {
        String message = e.getMessage(); // Message from thrown exception
        APIResponse apiResponse = new APIResponse(message, false);
        return new ResponseEntity<>(apiResponse, HttpStatus.NOT_FOUND);
    }
}
