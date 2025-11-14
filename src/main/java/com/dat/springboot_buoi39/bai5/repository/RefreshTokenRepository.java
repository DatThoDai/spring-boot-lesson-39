package com.dat.springboot_buoi39.bai5.repository;


import com.dat.springboot_buoi39.bai5.entity.RefreshToken;
import com.dat.springboot_buoi39.bai5.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {
    Optional<RefreshToken> findByToken(String token);
    void deleteByUser(Users user);
}
