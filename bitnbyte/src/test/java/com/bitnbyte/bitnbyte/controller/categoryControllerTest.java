package com.bitnbyte.bitnbyte.controller;

import com.bitnbyte.bitnbyte.dto.categoryDTO;
import com.bitnbyte.bitnbyte.service.catrgoryService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MockMvcBuilder;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.ResultMatcher;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.awt.*;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.web.servlet.function.RequestPredicates.contentType;

@ExtendWith(MockitoExtension.class)
class categoryControllerTest {

    @Mock
    private catrgoryService catrgoryservice;

    @InjectMocks
    private categoryController categoryController;

    //Its only get use for controller//
    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc= MockMvcBuilders.standaloneSetup(categoryController).build();
    }

    @AfterEach
    void tearDown() {
    }

    @Test
    void test_GetallCategory() throws Exception {

        categoryDTO categorydTO= new categoryDTO();
        categorydTO.setId(1l);
        categorydTO.setName("test");
        List<categoryDTO> catDTO=  List.of(categorydTO);
        when(catrgoryservice.getAllCategory()).thenReturn(catDTO);
        mockMvc.perform(get("/api/categories"))
                .andExpect(status().isOk())
               .andExpect(jsonPath("$.size()").value(catDTO.size()))
                .andExpect(jsonPath("$[0].name").value(categorydTO.getName()));


    }

    @Test
    void test_CreateCategory() throws Exception {

        categoryDTO categorydTO= new categoryDTO();
        categorydTO.setId(1l);
        categorydTO.setName("test");
       // List<categoryDTO> catDTO=  List.of(categorydTO);
        when(catrgoryservice.createCategory(any(categoryDTO.class))).thenReturn(categorydTO);
        mockMvc.perform(post("/api/categories")
        .contentType(MediaType.APPLICATION_JSON).content("{\n"+
           "    \"id\":1, \n"+
    "    \"name\":\"test\"\n"+
    "}"))
        .andExpect(status().isCreated()).andExpect(jsonPath("$.name").value(categorydTO.getName()));

    }
}