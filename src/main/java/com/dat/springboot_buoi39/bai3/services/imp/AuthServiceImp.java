package com.dat.springboot_buoi39.bai3.services.imp;

import com.dat.springboot_buoi39.bai3.entity.Users;
import com.dat.springboot_buoi39.bai3.repository.UserRepository;
import com.dat.springboot_buoi39.bai3.request.LoginRequest;
import com.dat.springboot_buoi39.bai3.services.AuthService;
import com.dat.springboot_buoi39.bai3.utils.JWTHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthServiceImp implements AuthService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JWTHelper jwtHelper;
    @Override
    public String login(LoginRequest request) {
        Optional<Users> optionalUser = userRepository.findByUsername(request.getUsername());
        if (optionalUser.isPresent()) {
            Users user = optionalUser.get();
            if (passwordEncoder.matches(request.getPassword(), user.getPassword())) {
                return jwtHelper.generateToken(user.getUsername(), user.getRoles());
            }
        }
        throw new RuntimeException("User not found.");
    }
}
