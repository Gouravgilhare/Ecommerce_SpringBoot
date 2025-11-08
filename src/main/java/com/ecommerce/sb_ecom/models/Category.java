package com.ecommerce.sb_ecom.models;


public class Category {
    private long categoryId;
    private String categoryName;

    public long getCategoryId() {
        return categoryId;
    }

    public  void setCategoryId(long categoryId) {
        this.categoryId = categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public Category(String categoryName, long categoryId) {
        this.categoryName = categoryName;
        this.categoryId = categoryId;
    }
}
