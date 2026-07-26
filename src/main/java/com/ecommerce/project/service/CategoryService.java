package com.ecommerce.project.service;

import com.ecommerce.project.model.Category;
import com.ecommerce.project.payload.CategoryDTO;
import com.ecommerce.project.payload.CategoryResponse;

import java.util.List;

/**
 * Service interface → defines contract for Category operations.
 * Keeps business logic abstracted from controllers.
 */
public interface CategoryService {

    /**
     * Fetch all categories.
     * @return CategoryResponse containing list of CategoryDTOs.
     */
    CategoryResponse getAllCategories(Integer pageNumber, Integer pageSize, String sortBy, String sortOrder);

    /**
     * Create a new category.
     * @param categoryDTO DTO containing category details.
     * @return Created CategoryDTO.
     */
    CategoryDTO createCategory(CategoryDTO categoryDTO);

    /**
     * Delete a category by ID.
     * @param categoryId ID of the category to delete.
     * @return Deleted CategoryDTO.
     */
    CategoryDTO deleteCategory(Long categoryId);

    /**
     * Update an existing category.
     * @param categoryDTO DTO containing updated category details.
     * @param categoryId ID of the category to update.
     * @return Updated CategoryDTO.
     */
    CategoryDTO updateCategory(CategoryDTO categoryDTO, Long categoryId);
}
