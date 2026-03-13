package com.capgemini.java_advanced.framework.spring.core_java_annotation_hybrid_relations.entity;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@Data
public class Project {

	@Value("201")
	private Integer projectId;

	@Value("Banking System")
	private String projectName;
}