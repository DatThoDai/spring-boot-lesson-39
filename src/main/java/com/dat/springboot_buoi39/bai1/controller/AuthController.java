package com.dat.springboot_buoi39.bai1.controller;

import com.dat.springboot_buoi39.bai1.request.RegisterRequest;
import com.dat.springboot_buoi39.bai1.services.UserServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserServices userServics;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request){
        return ResponseEntity.ok(userServics.register(request.getUsername(), request.getPassword()));
    }

}
