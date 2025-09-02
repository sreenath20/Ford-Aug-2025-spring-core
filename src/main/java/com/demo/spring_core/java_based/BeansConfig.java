package com.demo.spring_core.java_based;


import com.demo.spring_core.xml_based.Address;
import com.demo.spring_core.xml_based.Student;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration // class level annotation
public class BeansConfig {

    @Bean
    public Address address() {
        return new Address(55, "Delhi");
    }

    @Bean // method level
    public Student student1(Address address) { // method is used to assign object id
        return new Student(1, address,"Some name");
    }

    @Bean // method level
    public Student student2() { // method is used to assign object id
        return new Student(2, address(), "Some name 2");
    }

}
