package com.dat.springboot_buoi39.bai1.controller;

import com.dat.springboot_buoi39.bai1.services.UserServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @Autowired
    private UserServices userServices;

    @GetMapping("/hello")
    public ResponseEntity<?> hello(Authentication authentication){
        String username = authentication.getName();
        return ResponseEntity.ok(userServices.hello(username));
    }
}
