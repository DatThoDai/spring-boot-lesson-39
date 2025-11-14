package com.dat.springboot_buoi39.bai2.services.imp;

import com.dat.springboot_buoi39.bai2.entity.Users;
import com.dat.springboot_buoi39.bai2.repository.UserRepository;
import com.dat.springboot_buoi39.bai2.request.LoginRequest;
import com.dat.springboot_buoi39.bai2.request.RegisterRequest;
import com.dat.springboot_buoi39.bai2.services.AuthService;
import com.dat.springboot_buoi39.bai2.utils.JWTHelper;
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
    public String register(RegisterRequest registerRequest) {
        if(userRepository.findByUsername(registerRequest.getUsername()).isPresent()){
            throw new RuntimeException("Username da ton tai");
        }

        Users user = new Users();
        user.setUsername(registerRequest.getUsername());
        user.setEmail(registerRequest.getEmail());
        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        user.setEnabled(true);
        userRepository.save(user);
        return jwtHelper.generateToken(user.getUsername());
    }

    @Override
    public String login(LoginRequest loginRequest) {
        Optional<Users> optionalUser = userRepository.findByUsername(loginRequest.getUsername());
        if(optionalUser.isPresent()){
            Users user = optionalUser.get();
            if(passwordEncoder.matches(loginRequest.getPassword(),user.getPassword())){
                return jwtHelper.generateToken(user.getUsername());
            }
        }
        throw new RuntimeException("Sai thong tin dang nhap");
    }
}
