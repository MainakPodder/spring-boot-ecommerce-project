package com.ecommerce.project.repositories;

import com.ecommerce.project.model.Category;
import com.ecommerce.project.payload.CategoryDTO;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository interface for Category entity.
 * Extends JpaRepository to provide CRUD operations and query methods.
 */
public interface CategoryRepository extends JpaRepository<Category, Long> {

    /**
     * Find a category by its name.
     * @param categoryName name of the category
     * @return Category entity if found, otherwise null
     */
    Category findByCategoryName(String categoryName);
}
