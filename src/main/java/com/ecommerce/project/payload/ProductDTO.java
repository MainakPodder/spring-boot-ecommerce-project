package com.ecommerce.project.payload;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
//@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProductDTO {
    private Long productId; // allow null

    @NotBlank
    @Size(min = 3, message = "Product name must contain at least 3 characters.")
    private String productName;
    private String image;

    @NotBlank
    @Size(min = 6, message = "Product description must contain at least 6 characters.")
    private String description;
    private Integer quantity;
    private Double price;
    private Double discount;
    private Double specialPrice; // can be null in request, computed in backend
}
