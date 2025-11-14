package com.dat.springboot_buoi39.bai2.services;

import com.dat.springboot_buoi39.bai2.request.LoginRequest;
import com.dat.springboot_buoi39.bai2.request.RegisterRequest;

public interface AuthService {
    String register(RegisterRequest registerRequest);
    String login(LoginRequest loginRequest);
}
