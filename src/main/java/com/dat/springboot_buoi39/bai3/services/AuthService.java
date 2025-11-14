package com.dat.springboot_buoi39.bai3.services;

import com.dat.springboot_buoi39.bai3.request.LoginRequest;

public interface AuthService {
    String login(LoginRequest loginRequest);
}
