package com.demo.spring_core.annotation_based;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component(value = "demoProduct" )
//@Scope("singleton")
//@Scope("prototype")
public class Product { // default name of bean is name of class
    private Integer id;
    private String name;
    private Double price;
    // field level injection
    //@Autowired // DI
    private Company manufacturer;// resolution by 1. Type 2. name

    public Product() {
        this.id=1;
        this.name="Laptop";
        this.price=55000.0;
    }

    // Constructor injection
    //@Autowired
    public Product(Company manufacturer) {
        System.out.println("Autowired using constructor");
        this.manufacturer = manufacturer;
    }

    public Product(Integer id, String name, Double price, Company manufacturer) {
        System.out.println("Autowired using constructor");
        this.id = id;
        this.name = name;
        this.price = price;
        this.manufacturer = manufacturer;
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

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Company getManufacturer() {
        return manufacturer;
    }

    // setter injection
    @Autowired
    public void setManufacturer(Company manufacturer) {
        System.out.println("Setter injection");
        this.manufacturer = manufacturer;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", manufacturer=" + manufacturer +
                '}';
    }
}
