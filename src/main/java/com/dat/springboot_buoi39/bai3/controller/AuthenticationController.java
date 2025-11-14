package com.dat.springboot_buoi39.bai3.controller;

import com.dat.springboot_buoi39.bai3.request.LoginRequest;
import com.dat.springboot_buoi39.bai3.response.BaseResponse;
import com.dat.springboot_buoi39.bai3.services.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthenticationController {
    @Autowired
    private AuthService authService;
    @PostMapping("/login")
    public ResponseEntity<?> authenticate(@RequestBody LoginRequest loginRequest){
        BaseResponse response = new BaseResponse();
        response.setCode(HttpStatus.OK.value());
        response.setMessage("Đăng nhập thành công");
        response.setData(authService.login(loginRequest));
        return ResponseEntity.ok(response);
    }
}
