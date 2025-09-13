package com.bitnbyte.bitnbyte.dto;


import com.bitnbyte.bitnbyte.entity.Product;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
// DTO is the request which will come from client or user
//Than mapper will convert or map in entity
//Through it will store in Database.
@Data
@AllArgsConstructor
@NoArgsConstructor
//Swagger Related//
@Schema(
        name="Category",
        description ="Category"
)
public class categoryDTO {
    private Long id;
    private String name;
   private List<productDTO> product = new ArrayList<>();


}
