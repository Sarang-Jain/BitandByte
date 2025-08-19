package com.bitnbyte.bitnbyte.mapper;

import com.bitnbyte.bitnbyte.dto.productDTO;
import com.bitnbyte.bitnbyte.entity.Category;
import com.bitnbyte.bitnbyte.entity.Product;

public class productMapper {

    //Convert Entity(Product) to DTO (productDTO)

    public static Product toProductEntity(productDTO productdtO , Category category){
        Product product= new Product();
        product.setName(productdtO.getName());
        product.setDescription(productdtO.getDescription());
        product.setPrice(productdtO.getPrice());
        product.setId((productdtO.getId()));
        //Here we need to set catgory as well
        product.setCategory(category);
        return product;
    }
    //Convert  DTO (productDTO) to Entity(Product)

    public static productDTO toProductDTO(Product product){
        productDTO productdto = new productDTO();
        productdto.setDescription(product.getDescription());
        productdto.setName(product.getName());
        productdto.setPrice(product.getPrice());
        productdto.setCategoryId(product.getCategory().getId());
        productdto.setId(product.getId());
//        //Here we need to set catgory as well
        return productdto;
    }

 }

