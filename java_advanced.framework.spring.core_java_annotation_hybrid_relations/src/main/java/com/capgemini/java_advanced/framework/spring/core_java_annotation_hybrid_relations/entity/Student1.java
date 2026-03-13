package com.capgemini.java_advanced.framework.spring.core_java_annotation_hybrid_relations.entity;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@Data
public class Student1 {

	@Value("1")
	private Integer id;

	@Value("Aditya")
	private String name;

	@Value("aditya@gmail.com")
	private String email;

	@Value("9876543210")
	private Long contactNumber;

	@Autowired
	private Laptop laptop;

	@Autowired
	private List<Project> projects;

	@Autowired
	private Department department;

	@Autowired
	private List<Course> courses;
}