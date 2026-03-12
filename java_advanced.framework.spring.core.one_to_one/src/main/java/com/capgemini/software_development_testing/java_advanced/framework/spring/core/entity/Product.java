package com.capgemini.software_development_testing.java_advanced.framework.spring.core.entity;

import java.io.Serializable;

import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
public class Product implements Serializable {

    private Integer id;
    private String brand;
    private String name;
    private Double price;

    public Product(Integer id, String brand, String name, Double price) {
        this.id = id;
        this.brand = brand;
        this.name = name;
        this.price = price;
    }

}