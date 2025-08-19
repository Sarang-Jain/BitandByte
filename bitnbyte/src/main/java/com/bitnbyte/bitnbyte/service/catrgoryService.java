package com.bitnbyte.bitnbyte.service;

import com.bitnbyte.bitnbyte.dto.categoryDTO;
import com.bitnbyte.bitnbyte.entity.Category;
import com.bitnbyte.bitnbyte.mapper.categoryMapper;
import com.bitnbyte.bitnbyte.repository.categoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class catrgoryService {

    @Autowired
    private categoryRepository categoryrepository;

    /////////////////////////////////////////////////
    /// This method need to be corrected
    public categoryDTO createCategory(categoryDTO categorydto){

        Category category= categoryMapper.toCategoryEntity(categorydto);
        category= categoryrepository.save(category);
        return categoryMapper.tocategoryDTO(category);
    }
//    public Category createCategory(Category category) {
//
//        return categoryrepository.save(category);
//
//    }

}
