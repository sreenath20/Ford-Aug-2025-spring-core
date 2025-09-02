package com.demo.spring_core.annotation_based;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
    public static void main(String[] args) {

        ApplicationContext context = new AnnotationConfigApplicationContext(ApplicationConfig.class);
        Product product = context.getBean(Product.class);
        System.out.println(product);
        Product product2 = (Product) context.getBean("demoProduct");
        System.out.println(product2);
        System.out.println(product.hashCode() +":"+product2.hashCode());

    }
}
