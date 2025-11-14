package com.dat.springboot_buoi39.bai5.services.imp;

import com.dat.springboot_buoi39.bai5.dto.UserDTO;
import com.dat.springboot_buoi39.bai5.entity.RefreshToken;
import com.dat.springboot_buoi39.bai5.entity.Role;
import com.dat.springboot_buoi39.bai5.entity.Users;
import com.dat.springboot_buoi39.bai5.exceptions.BadRequestException;
import com.dat.springboot_buoi39.bai5.exceptions.ConflictException;
import com.dat.springboot_buoi39.bai5.exceptions.ResourceNotFoundException;
import com.dat.springboot_buoi39.bai5.exceptions.UnauthorizedException;
import com.dat.springboot_buoi39.bai5.mapper.UserMapper;
import com.dat.springboot_buoi39.bai5.repository.RoleRepository;
import com.dat.springboot_buoi39.bai5.repository.UserRepository;
import com.dat.springboot_buoi39.bai5.request.ChangePasswordRequest;
import com.dat.springboot_buoi39.bai5.request.LoginRequest;
import com.dat.springboot_buoi39.bai5.request.RegisterRequest;
import com.dat.springboot_buoi39.bai5.response.LoginResponse;
import com.dat.springboot_buoi39.bai5.services.AuthService;
import com.dat.springboot_buoi39.bai5.services.RefreshTokenService;
import com.dat.springboot_buoi39.bai5.utils.JWTHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthServiceImp implements AuthService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private RoleRepository roleRepository;
    @Autowired
    private RefreshTokenService refreshTokenService;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JWTHelper jwtHelper;
    @Autowired
    private UserMapper userMapper;

    @Override
    public String register(RegisterRequest request) {
        if(userRepository.existsByEmail(request.getEmail())){
            throw new ConflictException("Email đã được sử dụng");
        }
        if(userRepository.existsByUsername(request.getUsername())){
            throw new ConflictException("Username đã được sử dụng");
        }
        Users user = new Users();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        Role role = roleRepository.findByName("ROLE_USER").orElseThrow(() -> new ResourceNotFoundException("Role không tồn tại"));
        user.getRoles().add(role);
        userRepository.save(user);
        return "Đăng ký thành công";
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        Users user = userRepository.findByUsername(request.getUsername()).orElseThrow(() -> new UnauthorizedException("Tên đăng nhập hoặc mật khẩu không đúng"));
        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())){
            throw new UnauthorizedException("Tên đăng nhập hoặc mật khẩu không đúng");
        }
        String accessToken = jwtHelper.generateAccessToken(user.getUsername(), user.getRoles());
        RefreshToken refreshToken = refreshTokenService.createRefreshToken(user);
        return new LoginResponse(accessToken, refreshToken.getToken());
    }

    @Override
    public LoginResponse refreshToken(String refreshTokenString) {
        RefreshToken refreshToken = refreshTokenService.verifyRefreshToken(refreshTokenString);
        Users user = refreshToken.getUser();
        String newAccessToken = jwtHelper.generateAccessToken(user.getUsername(), user.getRoles());
        RefreshToken newRefreshToken = refreshTokenService.createRefreshToken(user);
        return new LoginResponse(newAccessToken, newRefreshToken.getToken());
    }

    @Override
    @Transactional
    public void logout(String refreshToken) {
        RefreshToken token = refreshTokenService.verifyRefreshToken(refreshToken);
        refreshTokenService.deleteRefreshToken(token);
    }

    @Override
    public UserDTO getCurrentUser(String username) {
        Users user = userRepository.findByUsername(username).orElseThrow(() -> new ResourceNotFoundException("Người dùng không tồn tại"));
        return userMapper.toUserDTO(user);
    }

    @Override
    @Transactional
    public void changePassword(String username, ChangePasswordRequest request) {
        Users user = userRepository.findByUsername(username).orElseThrow(() -> new ResourceNotFoundException("Người dùng không tồn tại"));
        if(!passwordEncoder.matches(request.getOldPassword(), user.getPassword())){
            throw new BadRequestException("Mật khẩu cũ không đúng");
        }
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);
    }
}
