package com.dat.springboot_buoi39.bai1.services.imp;

import com.dat.springboot_buoi39.bai1.entity.Users;
import com.dat.springboot_buoi39.bai1.repository.UserRepository;
import com.dat.springboot_buoi39.bai1.services.UserServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImp implements UserServices {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public String register(String username, String password) {
        Users user = new Users();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setEnabled(true);
        userRepository.save(user);
        return "Register successful";
    }

    @Override
    public String hello(String username) {
        return "Hello, " + username ;
    }
}
