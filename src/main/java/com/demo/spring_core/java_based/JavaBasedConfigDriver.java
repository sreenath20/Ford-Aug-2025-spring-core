package com.demo.spring_core.java_based;

import com.demo.spring_core.xml_based.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class JavaBasedConfigDriver {
    public static void main(String [] args){

        //ApplicationContext
       // AnnotationConfigApplicationContext
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(BeansConfig.class);
        Student student = (Student) context.getBean("student1");
        System.out.println(student);

        Student student2 = (Student) context.getBean("student2");
        System.out.println(student2);
        System.out.println("address hashcode of student 1 :"+student.getAddress().hashCode());
        System.out.println("address hashcode of student 2 :"+student2.getAddress().hashCode());
        //context.close(); // graceful termination of IOC
        context.registerShutdownHook();
    }
}
