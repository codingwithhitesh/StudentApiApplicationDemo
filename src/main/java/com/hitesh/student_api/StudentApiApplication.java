package com.hitesh.student_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

// ==========================================
// 1. THE MAIN CLASS (The Ignition/Engine)
// ==========================================
@SpringBootApplication
public class StudentApiApplication {

    public static void main(String[] args) {
        // This line starts the entire Spring Framework and the Tomcat Server
        System.out.println(">>> Hitesh, your Spring Boot Engine is bout to run!");
        SpringApplication.run(StudentApiApplication.class, args);
        System.out.println(">>> Hitesh, your Spring Boot Engine is now running!");
    }
}