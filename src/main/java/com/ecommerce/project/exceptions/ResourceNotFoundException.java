package com.ecommerce.project.exceptions;

/**
 * Custom exception for cases where a requested resource is not found.
 * Example: Product not found by ID or username not found by email.
 */
public class ResourceNotFoundException extends RuntimeException{
    String resourceName;
    String searchField;
    String searchValue;
    Long searchId;

    public ResourceNotFoundException() {
    }

    /**
     * Constructor for string-based search values.
     * Example: "Category not found with categoryName : abc"
     * Example: "User not found with email : abc@gmail.com"
     *
     * @param resourceName name of the resource (e.g., "Category", "User")
     * @param searchField  field used to search (e.g., "email", "username")
     * @param searchValue  value of the field (string type)
     */
    public ResourceNotFoundException(String resourceName,
                                     String searchField,
                                     String searchValue) {
        // Passes custom message to RuntimeException so getMessage() returns it in logs and API responses.
        super(String.format("%s not found with %s : %s", resourceName, searchField, searchValue));
        this.resourceName = resourceName;
        this.searchField = searchField;
        this.searchValue = searchValue;
    }

    /**
     * Constructor for numeric-based search values.
     * Example: "Product not found with id : 101"
     *
     * @param resourceName name of the resource (e.g., "User", "Product")
     * @param searchField  field used to search (e.g., "id")
     * @param searchId     numeric value of the field
     */
    public ResourceNotFoundException(String resourceName,
                                     String searchField,
                                     Long searchId) {
        // Passes custom message to RuntimeException so getMessage() returns it in logs and API responses.
        super(String.format("%s not found with %s : %d", resourceName, searchField, searchId));
        this.resourceName = resourceName;
        this.searchField = searchField;
        this.searchId = searchId;
    }
}
