package com.capgemini.software_development_testing.java_advanced.framework.spring.core.entity;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class Employee implements Serializable {

    private Integer id;
    private String name;
    private String mailId;
    private Long contactNumber;

}