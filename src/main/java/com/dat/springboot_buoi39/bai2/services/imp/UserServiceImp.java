package com.dat.springboot_buoi39.bai2.services.imp;

import com.dat.springboot_buoi39.bai2.entity.Users;
import com.dat.springboot_buoi39.bai2.repository.UserRepository;
import com.dat.springboot_buoi39.bai2.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImp implements UserService {
    @Autowired
    private UserRepository userRepository;
    @Override
    public Users getUserProfile(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(()-> new RuntimeException("User không tồn tại"));
    }
}
