package com.capgemini.java_advanced.framework.spring.corexml_annotation_hybrid_relations.execution;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.capgemini.java_advanced.framework.spring.corexml_annotation_hybrid_relations.entity.Student;

public class XmlApp {

	public static void execution() {

		ConfigurableApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

		Student student1 = context.getBean("student1", Student.class);
		Student student2 = context.getBean("student2", Student.class);

		System.out.println("=========== STUDENT 1 ===========");

		System.out.println("\nComplete Object:");
		System.out.println(student1);

		System.out.println("\n1:1 Relation (Student -> Laptop)");
		System.out.println(student1.getLaptop());

		System.out.println("\n1:M Relation (Student -> Projects)");
		System.out.println(student1.getProjects());

		System.out.println("\nM:1 Relation (Students -> Department)");
		System.out.println(student1.getDepartment());

		System.out.println("\nM:M Relation (Students -> Courses)");
		System.out.println(student1.getCourses());

		System.out.println("\n\n=========== STUDENT 2 ===========");

		System.out.println("\nComplete Object:");
		System.out.println(student2);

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