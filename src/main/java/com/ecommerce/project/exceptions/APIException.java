package com.ecommerce.project.exceptions;

/**
 * Custom exception for API-related errors.
 * Extends RuntimeException to allow unchecked exception handling.
 */
public class APIException extends RuntimeException{
    private static Long serialVersionUID = 1L;

    public APIException() {
    }

    /**
     * Constructor with custom error message.
     * @param message descriptive error message
     */
    public APIException(String message) {
        super(message);
    }

    /**
     * Constructor with custom error message and cause.
     * @param message descriptive error message
     * @param cause underlying exception cause
     */
    public APIException(String message, Throwable cause) {
        super(message, cause);
    }
}
