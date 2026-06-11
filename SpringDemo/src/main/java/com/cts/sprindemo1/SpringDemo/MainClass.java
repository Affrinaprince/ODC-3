package com.cts.sprindemo1.SpringDemo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.cts.autowireexample.Teacher;

public class MainClass {

	public static void main(String[] args) {
		ApplicationContext context =  new ClassPathXmlApplicationContext("autowire.xml");
	    Teacher teacher1 = (Teacher)context.getBean("trainer");
	    System.out.println(teacher1);
	    ((AbstractApplicationContext) context).registerShutdownHook();
	}

}
