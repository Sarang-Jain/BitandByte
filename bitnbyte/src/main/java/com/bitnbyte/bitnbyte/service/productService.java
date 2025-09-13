package com.bitnbyte.bitnbyte.service;


import com.bitnbyte.bitnbyte.dto.productDTO;
import com.bitnbyte.bitnbyte.entity.Category;
import com.bitnbyte.bitnbyte.entity.Product;
import com.bitnbyte.bitnbyte.mapper.productMapper;
import com.bitnbyte.bitnbyte.repository.categoryRepository;
import com.bitnbyte.bitnbyte.repository.productRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class productService {

    @Autowired
    private productRepository productrepository;

    @Autowired
    private categoryRepository categoryrepository;

    public productDTO createProduct(productDTO productDto) {

      Category category = categoryrepository.findById(productDto.getCategoryId()).orElseThrow(() -> new RuntimeException("Category not found"));

            Product product = productMapper.toProductEntity(productDto, category);
            product = productrepository.save(product);
            return productMapper.toProductDTO(product);
        }

//    public Product creatProduct(Product product){
//       // Long category= categoryrepository.findById(product.getCategory());
//
//        return productrepository.save(product);
//    }


//    public String getProduct(){
//        return null;
//    }

}
