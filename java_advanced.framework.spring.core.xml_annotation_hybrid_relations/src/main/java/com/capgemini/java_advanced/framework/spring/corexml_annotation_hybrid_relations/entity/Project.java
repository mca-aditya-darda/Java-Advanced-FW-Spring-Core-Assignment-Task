package com.capgemini.java_advanced.framework.spring.corexml_annotation_hybrid_relations.entity;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
@AllArgsConstructor
public class Project implements Serializable{

    private Integer projectId;
    private String projectName;
}