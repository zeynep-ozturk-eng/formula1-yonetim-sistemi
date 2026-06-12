package com.f1management.f1projesi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.f1management.f1projesi") 
public class F1projesiApplication {

    public static void main(String[] args) {
        SpringApplication.run(F1projesiApplication.class, args);
    }
}