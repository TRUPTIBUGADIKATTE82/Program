package com.example.DependencyEx;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class CdApplication {

    public static void main(String[] args) {
        // Load XML-based Spring context
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("e.xml");

        // Get bean from context
        Employee employee = (Employee) context.getBean("e1");

        // Print the employee object (uses toString())
        System.out.println(employee);

        context.close();
    }
}
