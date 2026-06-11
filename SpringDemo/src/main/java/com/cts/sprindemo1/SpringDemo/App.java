package com.cts.sprindemo1.SpringDemo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.cts.sprindemo1.SpringDemo.model.Employee;
import com.cts.sprindemo1.SpringDemo.model.HelloWorld;
import com.cts.sprindemo1.SpringDemo.model.Student;

public class App 
{
    public static void main( String[] args )
    {
  
 // setter injection
		/*
		 * ApplicationContext context = new ClassPathXmlApplicationContext("Beans.xml"); 
		 * HelloWorld objA =(HelloWorld) context.getBean("HelloBean"); 
		 * HelloWorld objB = (HelloWorld)
		 * context.getBean("Student"); 
		 * objA.getMessage(); 
		 * System.out.println(objB.getStudent_id()); 
		 * System.out.println(objB.getStudent_name()); 
		 * System.out.println(objB.getCourse());
		 */
    	
 //constructor injection
		/*
		 * ApplicationContext context = new ClassPathXmlApplicationContext("studentbean.xml"); 
		 * Student std1= (Student)context.getBean("student"); 
		 * System.out.println(std1);
		 */
    	
// collection values:
    	
    	ApplicationContext context = new ClassPathXmlApplicationContext("employeebean.xml");
    	Employee employee = (Employee)context.getBean("emp1");
    	System.out.println(employee);
    }
}
