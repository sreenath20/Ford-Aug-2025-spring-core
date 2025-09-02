package com.demo.spring_core.xml_based;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
// lifecycle hooks of spring beans ...
public class Student implements InitializingBean, DisposableBean {
    private Integer id;
    private String name;
    // student has-a dependency on address

    private Address address;


    public Student() {
    }

    public Student(Integer id, String name) {
        this.id = id;
        this.name = name;
    }
    // Constructor injection
    public Student(Integer id, Address address, String name) {
        System.out.println("Constructor is used to inject address");
        this.id = id;
        this.address = address;
        this.name = name;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Address getAddress() {
        return address;
    }

    //// setter injection
    public void setAddress(Address address) {
        System.out.println("Setter is used to inject address");
        this.address = address;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", address=" + address +
                '}';
    }

    @Override
    public void destroy() throws Exception {
        System.out.println("De allocating resources");
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("Allocating resources");
    }
}
