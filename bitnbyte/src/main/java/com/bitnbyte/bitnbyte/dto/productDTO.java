package com.bitnbyte.bitnbyte.dto;

import com.bitnbyte.bitnbyte.entity.Category;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class productDTO {


    private Long id;
    private String name;
    private String description;
    private Double price;
    private Long CategoryId;

}
