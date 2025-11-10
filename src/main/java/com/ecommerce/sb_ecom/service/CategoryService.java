package com.ecommerce.sb_ecom.service;

import com.ecommerce.sb_ecom.models.Category;

import java.util.List;

public interface CategoryService {
    List<Category> getAllCategories();
    void createCategory(Category category);
    String deleteCategory(Long categoryId);

    void updateCategory(Category category, Long categoryId);
}
