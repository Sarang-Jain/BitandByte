package com.bitnbyte.bitnbyte.service;

import com.bitnbyte.bitnbyte.dto.categoryDTO;
import com.bitnbyte.bitnbyte.entity.Category;
import com.bitnbyte.bitnbyte.exception.categoryAlreadyExistException;
import com.bitnbyte.bitnbyte.exception.categoryNotFoundException;
import com.bitnbyte.bitnbyte.repository.categoryRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.internal.verification.Times;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;

import static org.apache.tomcat.util.net.openssl.OpenSSLStatus.setName;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class catrgoryServiceTest {

    @Mock
    private categoryRepository categoryrepository;

    @InjectMocks
    private catrgoryService catrgoryservice;


    private Category category;

    private categoryDTO categorydTO;

    @BeforeEach
    void setUp() {
        category=new Category();
       category.setName("test");
        categorydTO= new categoryDTO();
        categorydTO.setName("test");

    }

    @AfterEach
    void tearDown() {
    }

    @Test
    void createCategory_ShouldCreated() {
        when(categoryrepository.findByName(categorydTO.getName())).thenReturn(Optional.empty());
        when(categoryrepository.save(any(Category.class))).thenReturn(category);
        categoryDTO savecate= catrgoryservice.createCategory(categorydTO);
        assertNotNull(savecate);
        assertEquals(savecate.getName(),categorydTO.getName());
    }

    @Test
    void createCategory_ShouldNotgetCreated() {
        when(categoryrepository.findByName(categorydTO.getName())).thenReturn(Optional.of(category));
       assertThrows(categoryAlreadyExistException.class,()->catrgoryservice.createCategory(categorydTO));
       //verify(categoryrepository, times(0)).save(any(Category.class));
    }

    @Test
    void getByID_Successful() {
        Long id=1L;
        when(categoryrepository.findById(id)).thenReturn(Optional.of(category));
        categoryDTO value=catrgoryservice.getByID(id);
        assertNotNull(value);
    }

    @Test
    void getByID_NoIDFoundl() {
        Long id=99L;
        when(categoryrepository.findById(id)).thenReturn(Optional.empty());
        //categoryDTO value=catrgoryservice.getByID(id);
        assertThrows(categoryNotFoundException.class,()->catrgoryservice.getByID(id));
    }

    @Test
    void getAllCategory() {
    }

    @Test
    void deleteCategoryById() {
    }

    @Test
    void updateCategorybyID() {
    }
}