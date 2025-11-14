package com.dat.springboot_buoi39.bai5.controller;

import com.dat.springboot_buoi39.bai5.dto.UserDTO;
import com.dat.springboot_buoi39.bai5.request.ChangePasswordRequest;
import com.dat.springboot_buoi39.bai5.request.LoginRequest;
import com.dat.springboot_buoi39.bai5.request.RefreshTokenRequest;
import com.dat.springboot_buoi39.bai5.request.RegisterRequest;
import com.dat.springboot_buoi39.bai5.response.BaseResponse;
import com.dat.springboot_buoi39.bai5.response.LoginResponse;
import com.dat.springboot_buoi39.bai5.services.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthenticationController {
    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request) {
        String message = authService.register(request);
        BaseResponse response = new BaseResponse();
        response.setCode(HttpStatus.CREATED.value());
        response.setMessage(message);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
        LoginResponse loginResponse = authService.login(request);
        BaseResponse response = new BaseResponse();
        response.setCode(HttpStatus.OK.value());
        response.setMessage("Đăng nhập thành công");
        response.setData(loginResponse);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/refresh")
    public ResponseEntity<?> refreshToken(@Valid @RequestBody RefreshTokenRequest request) {
        LoginResponse loginResponse = authService.refreshToken(request.getRefreshToken());
        BaseResponse response = new BaseResponse();
        response.setCode(HttpStatus.OK.value());
        response.setMessage("Làm mới token thành công");
        response.setData(loginResponse);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(@Valid @RequestBody RefreshTokenRequest request) {
        authService.logout(request.getRefreshToken());
        BaseResponse response = new BaseResponse();
        response.setCode(HttpStatus.OK.value());
        response.setMessage("Đăng xuất thành công");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUser(Authentication authentication) {
        String userName = authentication.getName();
        UserDTO userDTO = authService.getCurrentUser(userName);
        BaseResponse response = new BaseResponse();
        response.setCode(HttpStatus.OK.value());
        response.setMessage("Lấy thông tin người dùng thành công");
        response.setData(userDTO);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/change-password")
    public ResponseEntity<?> changePassword(Authentication authentication, @Valid @RequestBody ChangePasswordRequest request) {
        String userName = authentication.getName();
        authService.changePassword(userName, request);
        BaseResponse response = new BaseResponse();
        response.setCode(HttpStatus.OK.value());
        response.setMessage("Đổi mật khẩu thành công");
        return ResponseEntity.ok(response);
    }
 }
