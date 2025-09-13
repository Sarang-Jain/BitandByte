package com.bitnbyte.bitnbyte.controller;

import com.bitnbyte.bitnbyte.dto.productDTO;
import com.bitnbyte.bitnbyte.entity.Product;
import com.bitnbyte.bitnbyte.service.productService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")

public class productController {

    @Autowired
    private productService productservice;

@PostMapping
//public ResponseEntity<productDTO> createProduct(@RequestBody productDTO productDto){
//    return new ResponseEntity<>(productservice.createProduct(productDto), HttpStatus.CREATED);
    public productDTO createProduct(@RequestBody productDTO productDto){
        return productservice.createProduct(productDto);
}
//@PostMapping("/create")
//    public Product createproduct(@RequestBody Product product) {
//       return productservice.creatProduct(product);
//    }
}
