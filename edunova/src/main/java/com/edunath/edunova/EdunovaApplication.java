package com.edunath.edunova;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EdunovaApplication {

    public static void main(String[] args) {
        SpringApplication.run(EdunovaApplication.class, args);
        System.out.println("EduNath Application Started successfully on http://localhost:8081");
    }

}