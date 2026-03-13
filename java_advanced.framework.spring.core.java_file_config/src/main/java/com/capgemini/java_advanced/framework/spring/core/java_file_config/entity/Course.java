package com.capgemini.java_advanced.framework.spring.core.java_file_config.entity;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
@AllArgsConstructor
public class Course implements Serializable{

	private Integer courseId;
	private String courseName;
}