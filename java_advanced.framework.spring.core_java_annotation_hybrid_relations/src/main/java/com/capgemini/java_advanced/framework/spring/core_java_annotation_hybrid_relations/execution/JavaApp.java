package com.capgemini.java_advanced.framework.spring.core_java_annotation_hybrid_relations.execution;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.capgemini.java_advanced.framework.spring.core_java_annotation_hybrid_relations.configuration.JavaConfigurationFile;
import com.capgemini.java_advanced.framework.spring.core_java_annotation_hybrid_relations.entity.Student1;
import com.capgemini.java_advanced.framework.spring.core_java_annotation_hybrid_relations.entity.Student2;

public class JavaApp {

	public static void execution() {

		ConfigurableApplicationContext context = new AnnotationConfigApplicationContext(JavaConfigurationFile.class);

		Student1 s1 = context.getBean(Student1.class);
		Student2 s2 = context.getBean(Student2.class);

		System.out.println("=========== STUDENT 1 ===========");
		System.out.println(s1);

		System.out.println("\n=========== STUDENT 2 ===========");
		System.out.println(s2);

		context.close();
	}
}