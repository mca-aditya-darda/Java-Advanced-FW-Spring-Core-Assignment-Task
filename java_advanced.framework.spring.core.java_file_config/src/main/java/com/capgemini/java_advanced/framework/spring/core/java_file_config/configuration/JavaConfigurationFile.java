package com.capgemini.java_advanced.framework.spring.core.java_file_config.configuration;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.capgemini.java_advanced.framework.spring.core.java_file_config.entity.*;

@Configuration
public class JavaConfigurationFile {

	// Laptops
	@Bean
	public Laptop laptop1() {
		return new Laptop(1, "Dell");
	}

	@Bean
	public Laptop laptop2() {
		return new Laptop(2, "HP");
	}

	// Department
	@Bean
	public Department department() {
		return new Department(101, "Computer Science");
	}

	// Projects
	@Bean
	public Project project1() {
		return new Project(201, "Banking System");
	}

	@Bean
	public Project project2() {
		return new Project(202, "Ecommerce System");
	}

	@Bean
	public Project project3() {
		return new Project(203, "Library System");
	}

	@Bean
	public Project project4() {
		return new Project(204, "Hospital Management");
	}

	// Courses
	@Bean
	public Course course1() {
		return new Course(301, "Java");
	}

	@Bean
	public Course course2() {
		return new Course(302, "Spring");
	}

	@Bean
	public Course course3() {
		return new Course(303, "Hibernate");
	}

	// Student 1
	@Bean
	public Student student1() {

		List<Project> projects = new ArrayList<>();
		projects.add(project1());
		projects.add(project2());

		List<Course> courses = new ArrayList<>();
		courses.add(course1());
		courses.add(course2());

		return new Student(1, "Aditya", "aditya@gmail.com", 9876543210L, laptop1(), projects, department(), courses);
	}

	// Student 2
	@Bean
	public Student student2() {

		List<Project> projects = new ArrayList<>();
		projects.add(project3());
		projects.add(project4());

		List<Course> courses = new ArrayList<>();
		courses.add(course2());
		courses.add(course3());

		return new Student(2, "Rahul", "rahul@gmail.com", 9876501234L, laptop2(), projects, department(), courses);
	}
}