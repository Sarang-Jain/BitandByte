package com.bitnbyte.bitnbyte.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.apache.tomcat.util.http.fileupload.util.LimitedInputStream;

import java.util.List;

@Entity
@Getter@Setter
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;


    //Here Category can be only one and multiple product can list to it. Ex: Category - Electronics can have many products like Referegrator, Washing Machine, TV etc.
    // Hence we have added OnetoMany - OneCatrgoryManyProducts
    //Also we have created another class Product and added Category class variable category and mapped that to here, It is added in the Product class as if any change need to made in category should have reflected
    //Casecade define any changes need to casecade to all.
    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL)
    private List<Product> products;


}
