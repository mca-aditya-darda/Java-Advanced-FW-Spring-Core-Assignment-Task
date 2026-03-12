package com.capgemini.software_development_testing.java_advanced.framework.spring.core.execution;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.capgemini.software_development_testing.java_advanced.framework.spring.core.entity.Product;
import com.capgemini.software_development_testing.java_advanced.framework.spring.core.entity.Project;
import com.capgemini.software_development_testing.java_advanced.framework.spring.core.entity.Student;

public class JavaApp {

	public static void execution() {

		String xmlConfigurationFile = "applicationContext.xml";

		ConfigurableApplicationContext configurableApplicationContext = new ClassPathXmlApplicationContext(
				xmlConfigurationFile);

		Product product = configurableApplicationContext.getBean("product1", Product.class);

		System.out.println(product);

		Student student = configurableApplicationContext.getBean("student", Student.class);

		System.out.println(student);

		Project project = student.getProject();

		System.out.println(project);

		configurableApplicationContext.close();
	}

}