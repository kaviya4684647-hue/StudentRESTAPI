package com.StudentRESTAPI.StudentDetail;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {" com.StudentRESTAPI.StudentDetail","Controller","Model"})
public class App {
    public static void main(String[] args) {
    	System.out.println("Spring Boot Application Started");
        SpringApplication.run(App.class,args);
    }
}
