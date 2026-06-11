package com.cts.sprindemo1.SpringDemo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.cts.sprindemo1.SpringDemo.model.HelloWorld;

public class SingletonMain {
// scope (XML configuration)
	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("Beans.xml");
		
		HelloWorld singletonbean1 = (HelloWorld)context.getBean("singletonbean");
		System.out.println(singletonbean1.getMessage());
		System.out.println( "Hashcode : " + singletonbean1.hashCode());
		
		HelloWorld singletonbean2 = (HelloWorld)context.getBean("singletonbean");
		System.out.println(singletonbean2.getMessage());
		System.out.println( "Hashcode : " + singletonbean2.hashCode());
		
		HelloWorld prototype1 = (HelloWorld)context.getBean("prototypebean");
		System.out.println(prototype1.getMessage());
		System.out.println("Hascode: "+ prototype1.hashCode());
		
		HelloWorld prototype2 = (HelloWorld)context.getBean("prototypebean");
		System.out.println(prototype2.getMessage());
		System.out.println("Hascode: "+ prototype2.hashCode());

		
	}

}
