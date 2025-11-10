package com.ecommerce.sb_ecom.controller;


import com.ecommerce.sb_ecom.models.Category;
import com.ecommerce.sb_ecom.service.CategoryService;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
@RestController
@RequestMapping("/api")
public class CategoryController {

    @Autowired
    private CategoryService categoryService ;

    @RequestMapping(value=" /public/categories", method = RequestMethod.GET)
    public ResponseEntity<List<Category>> getAllCategories(){
        return ResponseEntity.ok(categoryService.getAllCategories());
    }

    @PostMapping(" /public/categories")
    public ResponseEntity<String> createCategory(@RequestBody Category category){
        categoryService.createCategory(category);
        return ResponseEntity.ok("Successfully add");
    }

    @DeleteMapping("api/admin/categories/{categoryId}")
    public ResponseEntity<String> deleteCategory(@PathVariable Long categoryId){

        try{

               String status =  categoryService.deleteCategory(categoryId);
                return new ResponseEntity<>(status, HttpStatus.OK);
         } catch (ResponseStatusException e) {
            return new ResponseEntity<>(e.getReason(), e.getStatusCode());
        }

    }

    @PutMapping(" /public/categories/{categoryId}")
    public ResponseEntity<String> updateCategory(@RequestBody Category category, @PathVariable Long categoryId){
        categoryService.updateCategory(category,categoryId);
        return ResponseEntity.status(HttpStatus.OK).body("Successfully updated "+categoryId);
    }

}
