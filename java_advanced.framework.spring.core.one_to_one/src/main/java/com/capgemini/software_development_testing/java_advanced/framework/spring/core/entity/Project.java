package com.capgemini.software_development_testing.java_advanced.framework.spring.core.entity;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Project implements Serializable {

    private Integer id;
    private String name;
    private String description;

}