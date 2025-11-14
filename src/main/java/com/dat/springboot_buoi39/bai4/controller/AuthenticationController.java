package com.dat.springboot_buoi39.bai4.controller;

import com.dat.springboot_buoi39.bai4.request.RefreshTokenRequest;
import com.dat.springboot_buoi39.bai4.request.SignInRequest;
import com.dat.springboot_buoi39.bai4.response.BaseResponse;
import com.dat.springboot_buoi39.bai4.response.LoginResponse;
import com.dat.springboot_buoi39.bai4.services.AuthenticationServices;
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
    private AuthenticationServices authenticationServices;

    @PostMapping("/sign-in")
    public ResponseEntity<?> signIn(@RequestBody SignInRequest signInRequest) {
        try {
            LoginResponse loginResponse = authenticationServices.login(signInRequest);
            BaseResponse response = new BaseResponse();
            response.setCode(HttpStatus.OK.value());
            response.setMessage("Đăng nhập thành công");
            response.setData(loginResponse);
            return ResponseEntity.ok(response);
        }catch (Exception e) {
            BaseResponse response = new BaseResponse();
            response.setCode(HttpStatus.UNAUTHORIZED.value());
            response.setMessage(e.getMessage());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
    }

    @PostMapping("/refresh")
    public ResponseEntity<?> refreshToken(@RequestBody RefreshTokenRequest refreshTokenRequest) {
        try {
            LoginResponse loginResponse = authenticationServices.refreshToken(refreshTokenRequest.getRefreshToken());
            BaseResponse response = new BaseResponse();
            response.setCode(HttpStatus.OK.value());
            response.setMessage("Làm mới token thành công");
            response.setData(loginResponse);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            BaseResponse response = new BaseResponse();
            response.setCode(HttpStatus.UNAUTHORIZED.value());
            response.setMessage(e.getMessage());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
    }
}
