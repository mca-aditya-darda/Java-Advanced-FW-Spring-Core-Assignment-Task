package com.capgemini.software_development_testing.java_advanced.framework.spring.core.entity;

import java.io.Serializable;

import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
public class Student implements Serializable {

    private Integer id;
    private String name;
    private String email;
    private Long contactNumber;

    private Project project;

}