package com.dat.springboot_buoi39.bai3;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.dat.springboot_buoi39.bai3")
public class Bai3Application {
    public static void main(String[] args) {
        System.setProperty("spring.config.name", "application-bai3");
        SpringApplication.run(Bai3Application.class, args);
    }
}
