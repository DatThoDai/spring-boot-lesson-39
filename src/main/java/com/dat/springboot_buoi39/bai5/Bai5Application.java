package com.dat.springboot_buoi39.bai5;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.dat.springboot_buoi39.bai5")
public class Bai5Application {
    public static void main(String[] args) {
        System.setProperty("spring.config.name", "application-bai5");
        SpringApplication.run(Bai5Application.class, args);
    }
}
