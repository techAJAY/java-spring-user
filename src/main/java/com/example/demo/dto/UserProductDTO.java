package com.example.demo.dto;

import com.example.demo.model.Product;

public class UserProductDTO {
    private Long userId;
    private String username;
    private Product product;

    public UserProductDTO(Long userId, String username, Product product) {
        this.userId = userId;
        this.username = username;
        this.product = product;
    }

    // Getters and Setters
    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }
}
