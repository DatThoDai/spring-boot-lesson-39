package com.dat.springboot_buoi39.bai3.controller;

import com.dat.springboot_buoi39.bai3.response.BaseResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    @GetMapping
    public ResponseEntity<?> adminPage(Authentication authentication){
        BaseResponse response = new BaseResponse();
        response.setCode(HttpStatus.OK.value());
        response.setMessage("Chỉ admin truy cập được");
        response.setData("Xin chào admin: " + authentication.getName());
        return ResponseEntity.ok(response);
    }
}
