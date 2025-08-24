package com.yash.ecommerce.domain;

public class Category {
    private int categoryId; // Auto-increment
    private String name; // Unique

    public Category() {}

    public int getCategoryId() {
        return categoryId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}