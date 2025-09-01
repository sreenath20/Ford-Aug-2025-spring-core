package com.demo.spring_core.xml_based;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class XmlDriver {
    public static void main(String [] args){

        // tight coupling
        Student student =  new Student(1,"Student");
        System.out.println(student);
        // Using we achieve inversion of control
        // create spring application context
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("beans.xml");

        Student student1 =(Student) applicationContext.getBean("student1");

        System.out.println(student1);
        Student student2 =(Student) applicationContext.getBean("student2");

        System.out.println(student2);
    }
}
