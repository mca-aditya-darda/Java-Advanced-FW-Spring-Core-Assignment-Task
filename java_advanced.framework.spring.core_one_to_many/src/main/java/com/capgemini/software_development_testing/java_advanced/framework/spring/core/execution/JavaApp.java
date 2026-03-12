package com.capgemini.software_development_testing.java_advanced.framework.spring.core.execution;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.capgemini.software_development_testing.java_advanced.framework.spring.core.entity.Student;

public class JavaApp {

	public static void execution() {

		String xmlConfigurationFile = "applicationContext.xml";

		ConfigurableApplicationContext context = new ClassPathXmlApplicationContext(xmlConfigurationFile);

		Student student = context.getBean("student", Student.class);

		System.out.println(student);

		context.close();
	}

}