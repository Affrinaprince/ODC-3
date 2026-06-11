package com.cts.sprindemo1.SpringDemo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.cts.sprindemo1.SpringDemo.model.JavaConfig;
import com.cts.sprindemo1.SpringDemo.model.ClassABC;
import com.cts.sprindemo1.SpringDemo.model.ClassXYZ;
import com.cts.sprindemo1.SpringDemo.model.HelloWorld; 

public class JavaMain {

	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(JavaConfig.class);
		HelloWorld helloworld = context.getBean(HelloWorld.class);
		helloworld.setMessage("Good Morning");
		System.out.println(helloworld.getMessage());
		ClassABC classabc = (ClassABC)context.getBean("bean1");
		System.out.println(classabc.toString());
		ClassXYZ classxyz = (ClassXYZ)context.getBean("bean2");
		System.out.println(classxyz.toString());
	}
}
