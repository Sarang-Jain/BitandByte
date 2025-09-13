package com.bitnbyte.bitnbyte.controller;

import com.bitnbyte.bitnbyte.dto.categoryDTO;
import com.bitnbyte.bitnbyte.entity.Category;

import com.bitnbyte.bitnbyte.exception.categoryAlreadyExistException;
import com.bitnbyte.bitnbyte.exception.categoryNotFoundException;
import com.bitnbyte.bitnbyte.service.catrgoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//Swagger Related//
@Tag(
        name="Category CURD operations",
        description = "Create Update READ adn DELETE Ops"
)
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
   // @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @PostMapping
    public ResponseEntity<?> createCategory(@RequestBody categoryDTO categorydTO ){
      //  try{
          categoryDTO savedCategory=  categoryService.createCategory(categorydTO);
            return new ResponseEntity<>(savedCategory, HttpStatus.CREATED);
//        } catch (categoryAlreadyExistException ex) {
           // return new ResponseEntity<>(ex.getMessage(), HttpStatus.CONFLICT);
        //}
    }
//
    @GetMapping("/{id}")
    public ResponseEntity<?> getCategoryByID(@PathVariable Long id){
       // try {
            return new ResponseEntity<>(categoryService.getByID(id), HttpStatus.OK);
//        } catch (categoryNotFoundException ex){
//            return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
        //}

    }

    //Swagger Related//
    @Operation(
            summary="Fetch aall the categories",
            description = "get oprtaion to perform"
    )
@GetMapping
    public List<categoryDTO> getallCategory() {
        return categoryService.getAllCategory();
    }

    //@PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @DeleteMapping("/{id}")
    public String deleteById(@PathVariable Long id){
        categoryService.deleteCategoryById(id);
        return "Category "+ id +" has been removed";
    }

   // @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @PatchMapping("/{id}")
    public categoryDTO updateproduct(@PathVariable Long id , @RequestBody categoryDTO categorydto ){
        return categoryService.updateCategorybyID(id,categorydto.getName());
    }


////
//    @PostMapping
//    public Category createCategory(@RequestBody Category category ){
//        return categoryService.createCategory(category);
//    }

}
