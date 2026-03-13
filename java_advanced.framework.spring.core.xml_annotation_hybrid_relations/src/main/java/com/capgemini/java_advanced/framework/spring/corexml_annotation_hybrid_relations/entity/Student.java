package com.capgemini.java_advanced.framework.spring.corexml_annotation_hybrid_relations.entity;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
@AllArgsConstructor
public class Student implements Serializable{

    @Value("1")
    private Integer id;

    @Value("Aditya")
    private String name;

    @Value("aditya@gmail.com")
    private String email;

    @Value("9876543210")
    private Long contactNumber;

    private Laptop laptop;          // 1:1
    private List<Project> projects; // 1:M
    private Department department;  // M:1
    private List<Course> courses;   // M:M
}