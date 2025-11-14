package com.dat.springboot_buoi39.bai4.services.imp;

import com.dat.springboot_buoi39.bai4.entity.RefreshToken;
import com.dat.springboot_buoi39.bai4.entity.Users;
import com.dat.springboot_buoi39.bai4.repository.RefreshTokenRepository;
import com.dat.springboot_buoi39.bai4.repository.UserRepository;
import com.dat.springboot_buoi39.bai4.request.SignInRequest;
import com.dat.springboot_buoi39.bai4.response.LoginResponse;
import com.dat.springboot_buoi39.bai4.services.AuthenticationServices;
import com.dat.springboot_buoi39.bai4.services.RefreshTokenService;
import com.dat.springboot_buoi39.bai4.utils.JWTHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class AuthenticationServiceSImp implements AuthenticationServices {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private RefreshTokenRepository refreshTokenRepository;
    @Autowired
    private JWTHelper jwtHelper;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private RefreshTokenService refreshTokenService;

    @Override
    public LoginResponse login(SignInRequest signInRequest) {
        Optional<Users> optionalUsers = userRepository.findByUsername(signInRequest.getUsername());
        if(optionalUsers.isPresent()){
            Users users = optionalUsers.get();
            if(passwordEncoder.matches(signInRequest.getPassword(), users.getPassword())){
                String accessToken = jwtHelper.generateAccessToken(users.getUsername());
                RefreshToken refreshToken = refreshTokenService.createRefreshToken(users);
                return new LoginResponse(accessToken, refreshToken.getToken());
            }
        }
        throw new RuntimeException("Tên đăng nhập hoặc mật khẩu không đúng");
    }

    @Override
    @Transactional
    public LoginResponse refreshToken(String refreshTokenString) {
        RefreshToken refreshToken = refreshTokenService.verifyRefreshToken(refreshTokenString);
        Users users = refreshToken.getUser();
        String newAccessToken = jwtHelper.generateAccessToken(users.getUsername());
        RefreshToken newRefreshToken = refreshTokenService.createRefreshToken(users);
        refreshTokenRepository.delete(refreshToken);
        return new LoginResponse(newAccessToken, newRefreshToken.getToken());
    }
}
