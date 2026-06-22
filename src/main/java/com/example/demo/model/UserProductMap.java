package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "user_product_map")
public class UserProductMap {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    @ManyToOne
    @JoinColumn(name = "userId", insertable = false, updatable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "productId")
    private Product product;

    //NOTE - Constructors
    public UserProductMap() {}

    public UserProductMap(Long userId, Product product) {
        this.userId = userId;
        this.product = product;
    }

    //NOTE - Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public User getUser() { return user; } // <-- add this
    public void setUser(User user) { this.user = user; } // <-- add this

    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }
}
