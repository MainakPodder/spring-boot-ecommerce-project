package com.ecommerce.project.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name = "cart_items")
@NoArgsConstructor
@AllArgsConstructor
public class CartItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cartItemId;

    // Many cart items belong to one cart
    @ManyToOne
    @JoinColumn(name = "cart_id")
    // Foreign key column "cart_id" in cart_items table
    private Cart cart;

    // Many cart items belong to one cart
    @ManyToOne
    @JoinColumn(name = "product_id")
    // Foreign key column "product_id" in cart_items table
    private Product product;

    private Integer quantity;
    private double discount;
    private double productPrice;
}
