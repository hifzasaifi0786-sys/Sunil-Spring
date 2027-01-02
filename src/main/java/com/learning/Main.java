package com.learning;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.learning.entity.Address;
import com.learning.entity.Employee;

public class Main {

public static void main(String[] args) {
	 
ApplicationContext ioc = new ClassPathXmlApplicationContext("application-context.xml");
Employee bean1 = ioc.getBean("emp1",Employee.class);	
System.out.println(bean1);	
//System.out.println("EMP2.............................");
//Employee bean2 = ioc.getBean("emp2",Employee.class);	
//System.out.println(bean2);	
// 
//lombook use krenge
//Address add1  = new Address("Delhi","UP");
//
//System.out.println(add1);	
//	
}	
	
	
	
	
	
}
