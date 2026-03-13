package com.capgemini.java_advanced.framework.spring.core.java_file_config.entity;

import java.io.Serializable;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
@AllArgsConstructor
public class Student implements Serializable{

	private Integer id;
    private String name;
    private String email;
    private Long contactNumber;

    private Laptop laptop;            // 1:1
    private List<Project> projects;   // 1:M
    private Department department;    // M:1
    private List<Course> courses;     // M:M
}