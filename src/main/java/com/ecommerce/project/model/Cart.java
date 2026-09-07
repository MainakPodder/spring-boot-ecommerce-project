package com.ecommerce.project.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@Table(name = "carts")
@NoArgsConstructor
@AllArgsConstructor
public class Cart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cartId;

    // Each cart is associated with one user.
    // One user has one cart, and one cart belongs to one user.
    @OneToOne
    @JoinColumn(name = "user_id")
    // Foreign key column "user_id" in carts table
    private User user;

    // A cart can contain multiple cart items.
    @OneToMany(mappedBy = "cart", cascade = {CascadeType.ALL}, orphanRemoval = true)
    // mappedBy = "cart" → CartItem owns the relationship (it has a "cart" field)
    // cascade = ALL → operations on Cart propagate to CartItems
    // orphanRemoval = true → If a CartItem is removed from the list, it’s deleted from the DB automatically.
    private List<CartItem> cartItems = new ArrayList<>();

    private Double totalPrice = 0.0;
}
