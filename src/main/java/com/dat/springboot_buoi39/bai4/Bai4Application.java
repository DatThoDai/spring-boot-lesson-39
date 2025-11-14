package com.dat.springboot_buoi39.bai4;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.dat.springboot_buoi39.bai4")
public class Bai4Application {
    public static void main(String[] args) {
        System.setProperty("spring.config.name", "application-bai4");
        SpringApplication.run(Bai4Application.class, args);
    }
}
