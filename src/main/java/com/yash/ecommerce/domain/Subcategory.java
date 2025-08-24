package com.yash.ecommerce.domain;

public class Subcategory {
    private int subcategoryId; // Auto-increment
    private String name;
    private int categoryId; // Foreign key

    public Subcategory() {}

    public int getSubcategoryId() {
        return subcategoryId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }
}
