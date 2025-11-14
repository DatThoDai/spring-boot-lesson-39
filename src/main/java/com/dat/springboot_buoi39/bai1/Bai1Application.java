package com.dat.springboot_buoi39.bai1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.dat.springboot_buoi39.bai1")
public class Bai1Application {
    public static void main(String[] args) {
        System.setProperty("spring.config.name", "application-bai1");
        SpringApplication.run(Bai1Application.class, args);
    }
}
