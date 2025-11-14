package com.dat.springboot_buoi39.bai5.services.imp;

import com.dat.springboot_buoi39.bai5.entity.RefreshToken;
import com.dat.springboot_buoi39.bai5.entity.Users;
import com.dat.springboot_buoi39.bai5.exceptions.UnauthorizedException;
import com.dat.springboot_buoi39.bai5.repository.RefreshTokenRepository;
import com.dat.springboot_buoi39.bai5.services.RefreshTokenService;
import com.dat.springboot_buoi39.bai5.utils.JWTHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class RefreshTokenServiceImp implements RefreshTokenService {
    @Autowired
    private RefreshTokenRepository refreshTokenRepository;
    @Autowired
    private JWTHelper jwtHelper;
    
    @Override
    @Transactional
    public RefreshToken createRefreshToken(Users user) {
        refreshTokenRepository.deleteByUser(user);
        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setUser(user);
        refreshToken.setToken(jwtHelper.generateRefreshToken(user.getUsername()));
        refreshToken.setExpiryDate(LocalDateTime.now().plusDays(7));
        refreshToken.setCreatedAt(LocalDateTime.now());
        return refreshTokenRepository.save(refreshToken);
    }

    @Override
    @Transactional
    public RefreshToken verifyRefreshToken(String token){
        RefreshToken refreshToken = refreshTokenRepository.findByToken(token).orElseThrow(() -> new UnauthorizedException("RefreshToken không tồn tại"));
        if(refreshToken.getExpiryDate().isBefore(LocalDateTime.now())){
            refreshTokenRepository.delete(refreshToken);
            throw new UnauthorizedException("RefreshToken đã hết hạn, vui lòng đăng nhập lại");
        }
        return refreshToken;
    }

    @Override
    @Transactional
    public void deleteRefreshToken(RefreshToken refreshToken) {
        refreshTokenRepository.delete(refreshToken);
    }
}
