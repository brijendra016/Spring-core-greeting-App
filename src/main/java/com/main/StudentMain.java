package com.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.model.Address;
import com.model.Student;

public class StudentMain {

	public static void main(String[] args) {
		 
				ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
				//Fetch the bean
				Student cust = (Student) context.getBean("Student");
				
				//access the variables, methods
				System.out.println(cust.getName());
				
				Address address = context.getBean(Address.class);
				System.out.println(cust.getAdd());
				
				

	}

}
