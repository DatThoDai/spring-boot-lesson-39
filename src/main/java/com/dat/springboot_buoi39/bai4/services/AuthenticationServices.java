package com.dat.springboot_buoi39.bai4.services;

import com.dat.springboot_buoi39.bai4.request.SignInRequest;
import com.dat.springboot_buoi39.bai4.response.LoginResponse;

public interface AuthenticationServices {
    LoginResponse login(SignInRequest request);
    LoginResponse refreshToken(String refreshToken);
}
