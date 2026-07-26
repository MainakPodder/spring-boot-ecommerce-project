package com.ecommerce.project.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * JPA Entity representing a Category in the system.
 * Maps to the "categories" table in the database.
 */
@Entity(name = "categories") // Marks this class as a JPA entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Category {

    /**
     * Unique identifier for the category.
     * Auto-generated using identity strategy.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long categoryId;

    /**
     * Name of the category.
     * - Must not be blank.
     * - Minimum length of 5 characters.
     */
    @NotBlank(message = "Category name cannot be blank.")
    @Size(min = 5, message = "Category name must contain at least 5 characters.")
    private String categoryName;

    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL)
    private List<Product> products;
}
