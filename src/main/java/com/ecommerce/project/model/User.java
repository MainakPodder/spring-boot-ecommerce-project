package com.ecommerce.project.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "users",
        uniqueConstraints = {
        @UniqueConstraint(columnNames = {"username"}),
        @UniqueConstraint(columnNames = {"email"})
})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long userId;

    @NotBlank
    @Size(max = 20)
    @Column(name = "username")
    private String username;

    @NotBlank
    @Size(max = 50)
    @Email
    @Column(name = "email")
    private String email;

    @NotBlank
    @Size(max = 120)
    @Column(name = "password")
    private String password;

    public User(String username, String email, String password) {
        this.username = username;
        this.email = email;
        this.password = password;
    }

    // Many-to-Many relationship with Role
    // EAGER: Roles are loaded immediately when a user is fetched.
    // CascadeType.PERSIST → Saves roles when saving a user.
    // CascadeType.MERGE → Updates roles when updating a user.
    @Getter
    @Setter
    @ManyToMany(fetch = FetchType.EAGER) // ,cascade = {CascadeType.PERSIST, CascadeType.MERGE}
    @JoinTable(
            name = "user_role", // Acts as a junction table to store associations. | Contains user_id and role_id.
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> role = new HashSet<>();

    // Many-to-Many relationship with Role
    // EAGER: Fetches roles immediately alongside user data
    // orphanRemoval: ensures cleanup of orphaned products when a user is deleted.
    @Setter
    @Getter
    @OneToMany(mappedBy = "user",
            fetch = FetchType.EAGER,
            cascade = {CascadeType.PERSIST, CascadeType.MERGE},
            orphanRemoval = true)
    @ToString.Exclude
    private Set<Product> products;

    // User entity is the owner of the relationship
    // CascadeType.PERSIST → Saves addresses when saving a user.
    // CascadeType.MERGE → Updates addresses when updating a user.
    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "user_address", // Managed via a join table: user_address.
            joinColumns = @JoinColumn(name = "user_id"), // user_id → Links to User.
            inverseJoinColumns = @JoinColumn(name = "address_id") // address_id → Links to Address.
    )
    private List<Address> addresses = new ArrayList<>();

    @ToString.Exclude
    @OneToOne(mappedBy = "user", cascade = {CascadeType.ALL}, orphanRemoval = true)
    private Cart cart;
}
