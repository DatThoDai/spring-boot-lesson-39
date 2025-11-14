package com.dat.springboot_buoi39.bai5.services;

import com.dat.springboot_buoi39.bai5.entity.RefreshToken;
import com.dat.springboot_buoi39.bai5.entity.Users;

public interface RefreshTokenService {
    RefreshToken createRefreshToken(Users user);
    RefreshToken verifyRefreshToken(String token);
    void deleteRefreshToken(RefreshToken refreshToken);
}
