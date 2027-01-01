package com.learning;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.learning.entity.Employee;

public class Main {

public static void main(String[] args) {
//bean bnane ka kisse suna tha applicationcontext naam ka ek interface tha  
	 
ApplicationContext ioc = new ClassPathXmlApplicationContext("application-context.xml");
Employee bean = ioc.getBean("emp1",Employee.class);	
System.out.println(bean);	
	
System.out.println("............CALLING A EMP2............");

Employee bean2 = ioc.getBean("emp2",Employee.class);	
System.out.println(bean);	




//agr bean ban hoga to tostring call hoga to tostring call hoga toh object print hona chahiye	
	
	
}	
	
	
	
	
	
}
