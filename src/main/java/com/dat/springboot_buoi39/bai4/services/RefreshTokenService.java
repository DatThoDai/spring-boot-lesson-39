package com.dat.springboot_buoi39.bai4.services;

import com.dat.springboot_buoi39.bai4.entity.RefreshToken;
import com.dat.springboot_buoi39.bai4.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RefreshTokenService{
    RefreshToken createRefreshToken(Users user);

    RefreshToken verifyRefreshToken(String token);
}
