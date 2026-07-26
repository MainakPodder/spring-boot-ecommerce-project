package com.ecommerce.project.payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Response wrapper for Category API.
 * Encapsulates category data along with optional pagination metadata.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoryResponse {

    // List of category DTOs returned in the response.
    private List<CategoryDTO> content;

    // Pagination metadata → useful for large datasets.
    private Integer pageNumber;
    private Integer pageSize;
    private Long totalElements;
    private Integer totalPages;
    private boolean lastPage;
}
