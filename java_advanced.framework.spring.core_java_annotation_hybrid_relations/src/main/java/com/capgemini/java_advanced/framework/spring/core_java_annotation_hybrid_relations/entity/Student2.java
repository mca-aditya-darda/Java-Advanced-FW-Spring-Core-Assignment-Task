package com.capgemini.java_advanced.framework.spring.core_java_annotation_hybrid_relations.entity;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@Data
public class Student2 {

	@Value("2")
	private Integer id;

	@Value("Rahul")
	private String name;

	@Value("rahul@gmail.com")
	private String email;

	@Value("9876501234")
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