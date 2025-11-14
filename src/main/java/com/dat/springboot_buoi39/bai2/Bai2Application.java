package com.dat.springboot_buoi39.bai2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.dat.springboot_buoi39.bai2")
public class Bai2Application {
    public static void main(String[] args) {
        System.setProperty("spring.config.name", "application-bai2");
        SpringApplication.run(Bai2Application.class, args);
    }
}
