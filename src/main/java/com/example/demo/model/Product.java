package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String productname;

    @Column(nullable = false)
    private String price;

    @Column(nullable = false)
    private String category;

    // getters and setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProductname() {
        return productname;
    }

    //NOTE - Trim + normalize spaces
    public void setProductname(String productname) {
        if (productname != null) {
            this.productname = productname.trim().replaceAll("\\s+", " ");
        }
    }

    public String getPrice() {
        return price;
    }

    // (Optional) trim price too
    public void setPrice(String price) {
        if (price != null) {
            this.price = price.trim();
        }
    }

    public String getCategory() {
        return category;
    }

    // (Optional) trim category
    public void setCategory(String category) {
        if (category != null) {
            this.category = category.trim();
        }
    }
}
