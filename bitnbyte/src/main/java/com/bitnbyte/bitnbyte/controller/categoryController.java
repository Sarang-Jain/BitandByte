package com.bitnbyte.bitnbyte.controller;

import com.bitnbyte.bitnbyte.dto.categoryDTO;
import com.bitnbyte.bitnbyte.entity.Category;

import com.bitnbyte.bitnbyte.service.catrgoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/categories")
public class categoryController {


   // private final catrgoryService CategoryService;

//    public categoryController(catrgoryService CategoryService) {
//        this.CategoryService = CategoryService;
//    }

    @Autowired
    private catrgoryService categoryService;

    /// This method need to be corrected
    @PostMapping
    public ResponseEntity<categoryDTO> createCategory(@RequestBody categoryDTO categorydTO ){
        return new ResponseEntity<>(categoryService.createCategory(categorydTO), HttpStatus.CREATED);
    }
////
//    @PostMapping
//    public Category createCategory(@RequestBody Category category ){
//        return categoryService.createCategory(category);
//    }

}
