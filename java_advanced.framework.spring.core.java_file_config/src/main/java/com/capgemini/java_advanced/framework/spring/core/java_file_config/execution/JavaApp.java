package com.capgemini.java_advanced.framework.spring.core.java_file_config.execution;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.capgemini.java_advanced.framework.spring.core.java_file_config.configuration.JavaConfigurationFile;
import com.capgemini.java_advanced.framework.spring.core.java_file_config.entity.Student;

public class JavaApp {

	public static void execution() {

		ConfigurableApplicationContext context =
				new AnnotationConfigApplicationContext(JavaConfigurationFile.class);

		Student student1 = context.getBean("student1", Student.class);
		Student student2 = context.getBean("student2", Student.class);

		System.out.println("\n========== STUDENT 1 ==========");

		System.out.println("\n1:1 Relation (Student -> Laptop)");
		System.out.println(student1.getLaptop());

		System.out.println("\n1:M Relation (Student -> Projects)");
		System.out.println(student1.getProjects());

		System.out.println("\nM:1 Relation (Students -> Department)");
		System.out.println(student1.getDepartment());

		System.out.println("\nM:M Relation (Students -> Courses)");
		System.out.println(student1.getCourses());

		System.out.println("\n========== STUDENT 2 ==========");

		System.out.println("\n1:1 Relation (Student -> Laptop)");
		System.out.println(student2.getLaptop());

		System.out.println("\n1:M Relation (Student -> Projects)");
		System.out.println(student2.getProjects());

		System.out.println("\nM:1 Relation (Students -> Department)");
		System.out.println(student2.getDepartment());

		System.out.println("\nM:M Relation (Students -> Courses)");
		System.out.println(student2.getCourses());

		context.close();
	}
}