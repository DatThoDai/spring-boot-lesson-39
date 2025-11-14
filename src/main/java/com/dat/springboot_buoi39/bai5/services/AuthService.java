package com.dat.springboot_buoi39.bai5.services;

import com.dat.springboot_buoi39.bai5.dto.UserDTO;
import com.dat.springboot_buoi39.bai5.request.ChangePasswordRequest;
import com.dat.springboot_buoi39.bai5.request.LoginRequest;
import com.dat.springboot_buoi39.bai5.request.RegisterRequest;
import com.dat.springboot_buoi39.bai5.response.LoginResponse;

public interface AuthService {
    String register (RegisterRequest request);
    LoginResponse login (LoginRequest request);
    LoginResponse refreshToken (String refreshToken);
    void logout (String refreshToken);
    UserDTO getCurrentUser(String username);
    void changePassword(String username, ChangePasswordRequest request);
}
