package com.bitnbyte.bitnbyte.service;

import com.bitnbyte.bitnbyte.dto.categoryDTO;
import com.bitnbyte.bitnbyte.entity.Category;
import com.bitnbyte.bitnbyte.exception.categoryAlreadyExistException;
import com.bitnbyte.bitnbyte.exception.categoryNotFoundException;
import com.bitnbyte.bitnbyte.mapper.categoryMapper;
import com.bitnbyte.bitnbyte.repository.categoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class catrgoryService {

    @Autowired
    private categoryRepository categoryrepository;

    /////////////////////////////////////////////////
    /// This method need to be corrected
    public categoryDTO createCategory(categoryDTO categorydto){

        Optional<Category> Categoryname= categoryrepository.findByName(categorydto.getName());

        if (Categoryname.isPresent()){
            throw new categoryAlreadyExistException("Category "+ categorydto.getName() +" already present");
        }
        Category category= categoryMapper.toCategoryEntity(categorydto);
        category= categoryrepository.save(category);
        return categoryMapper.tocategoryDTO(category);
    }

    public categoryDTO getByID(Long id){
//           Category category= categoryMapper.toCategoryEntity(categorydtoID);
         Category category1 = categoryrepository.findById(id).orElseThrow(()->new categoryNotFoundException("Category "+ id +" doesn't exist"));
            return categoryMapper.tocategoryDTO(category1);


    }


    public List<categoryDTO> getAllCategory(){
        return categoryrepository.findAll().stream().map(categoryMapper::tocategoryDTO).toList();
    }


    public String deleteCategoryById(Long id){
       categoryrepository.deleteById(id);
       return "Deleted Successfully";
    }

    public categoryDTO updateCategorybyID(Long id,String name){
       Category category= categoryrepository.findById(id).orElseThrow(()->new RuntimeException("not found"));
        category.setName(name);
        categoryrepository.save(category);
       // String category1= category.setName();
        return categoryMapper.tocategoryDTO(category);
    }
//    public Category createCategory(Category category) {
//
//        return categoryrepository.save(category);
//
//    }

}
