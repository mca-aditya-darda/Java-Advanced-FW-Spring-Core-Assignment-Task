package com.capgemini.java_advanced.framework.spring.core_java_annotation_hybrid_relations.entity;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@Data
public class Department {

	@Value("101")
	private Integer deptId;

	@Value("Computer Science")
	private String deptName;
}