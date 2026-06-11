package com.cts.componentexample;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AppMain {

	public static void main(String[] args) {
		
		ApplicationContext context = new ClassPathXmlApplicationContext("Componentexample.xml");
		Student stud = (Student)context.getBean("studentBean");
		System.out.println(stud);
	}

}
