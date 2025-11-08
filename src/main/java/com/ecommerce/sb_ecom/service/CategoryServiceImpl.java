package com.ecommerce.sb_ecom.service;

import com.ecommerce.sb_ecom.models.Category;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.lang.Object;

@Service
public class CategoryServiceImpl implements  CategoryService{

    private List<Category> categories = new ArrayList<>();

    public long nextId= 1L;

    @Override
    public List<Category> getAllCategories(){
        return categories;
    }

    @Override
    public void createCategory(Category category){
        category.setCategoryId(nextId++);
        categories.add(category);

    }

    @Override
    public String deleteCategory(Long categoryId){

        Category category = categories.stream()
                        .filter(c-> c.getCategoryId() == categoryId)
                                .findFirst()
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND, ("Category Not found!")));


        categories.remove(categoryId);
        return "Category "+categoryId+" Deleted Successfully!! ";


        }


}
