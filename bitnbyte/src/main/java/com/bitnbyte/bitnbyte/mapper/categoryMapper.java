package com.bitnbyte.bitnbyte.mapper;

import com.bitnbyte.bitnbyte.dto.categoryDTO;
import com.bitnbyte.bitnbyte.dto.productDTO;
import com.bitnbyte.bitnbyte.entity.Category;

public class categoryMapper {


    // Request will come first to DTO from client or user
//Than mapper will convert or map in entity
//Through it will store in Database.


    // convert DTO(categoryDTO) to Entity(Category)
public static Category toCategoryEntity(categoryDTO categorydTO){
    Category category = new Category();
    category.setName(categorydTO.getName());
    category.setId(categorydTO.getId());
    //categorydTO=  category.setProducts(categorydTO.getProduct().stream().map(productMapper::toProductDTO).toList());
    return category;
}

    //  Entity to DTO
    public static categoryDTO tocategoryDTO(Category category){
        categoryDTO categorydtO = new categoryDTO();
        categorydtO.setName(category.getName());
        categorydtO.setId(category.getId());
//        categorydtO.setProduct(category.getProducts().stream().map(productMapper::toProductDTO).toList());
        return categorydtO;
    }

}
