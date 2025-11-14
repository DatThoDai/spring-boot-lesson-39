package com.dat.springboot_buoi39.bai5.services;

import com.dat.springboot_buoi39.bai5.dto.UserDTO;
import com.dat.springboot_buoi39.bai5.entity.RefreshToken;
import com.dat.springboot_buoi39.bai5.entity.Role;
import com.dat.springboot_buoi39.bai5.entity.Users;
import com.dat.springboot_buoi39.bai5.mapper.UserMapper;
import com.dat.springboot_buoi39.bai5.repository.RefreshTokenRepository;
import com.dat.springboot_buoi39.bai5.repository.RoleRepository;
import com.dat.springboot_buoi39.bai5.repository.UserRepository;
import com.dat.springboot_buoi39.bai5.request.ChangePasswordRequest;
import com.dat.springboot_buoi39.bai5.request.LoginRequest;
import com.dat.springboot_buoi39.bai5.request.RegisterRequest;
import com.dat.springboot_buoi39.bai5.response.LoginResponse;
import com.dat.springboot_buoi39.bai5.services.imp.AuthServiceImp;
import com.dat.springboot_buoi39.bai5.services.imp.RefreshTokenServiceImp;
import com.dat.springboot_buoi39.bai5.utils.JWTHelper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("AuthService Unit Tests")
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private RoleRepository roleRepository;

    @Mock
    private RefreshTokenRepository refreshTokenRepository;

    @Mock
    private RefreshTokenServiceImp refreshTokenService;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JWTHelper jwtHelper;

    @InjectMocks
    private AuthServiceImp authService;

    private Users testUser;
    private Role testRole;
    private RegisterRequest registerRequest;
    private LoginRequest loginRequest;
    private RefreshToken refreshToken;

    @BeforeEach
    void setUp() {
        testRole = new Role();
        testRole.setId(1L);
        testRole.setName("ROLE_USER");

        testUser = new Users();
        testUser.setId(1L);
        testUser.setUsername("testuser@gmail.com");
        testUser.setEmail("testuser@gmail.com");
        testUser.setPassword("$2a$10$encodedPassword");
        testUser.setEnabled(true);
        testUser.setRoles(Set.of(testRole));

        registerRequest = new RegisterRequest();
        registerRequest.setUsername("newuser@gmail.com");
        registerRequest.setEmail("newuser@gmail.com");
        registerRequest.setPassword("password123");

        loginRequest = new LoginRequest();
        loginRequest.setUsername("testuser@gmail.com");
        loginRequest.setPassword("password123");

        refreshToken = new RefreshToken();
        refreshToken.setId(1L);
        refreshToken.setToken("refresh-token-123");
        refreshToken.setUser(testUser);
        refreshToken.setExpiryDate(LocalDateTime.now().plusDays(7));
    }

    @Test
    @DisplayName("Register - Success")
    void testRegister_Success() {
        when(userRepository.existsByUsername(anyString())).thenReturn(false);
        when(userRepository.existsByEmail(anyString())).thenReturn(false);
        when(roleRepository.findByName("ROLE_USER")).thenReturn(Optional.of(testRole));
        when(passwordEncoder.encode(anyString())).thenReturn("$2a$10$encodedPassword");
        when(userRepository.save(any(Users.class))).thenReturn(testUser);

        String result = authService.register(registerRequest);

        assertEquals("Đăng ký thành công", result);
        verify(userRepository, times(1)).save(any(Users.class));
        verify(passwordEncoder, times(1)).encode(anyString());
    }

    @Test
    @DisplayName("Register - Failed: Username đã tồn tại")
    void testRegister_UsernameExists() {
        when(userRepository.existsByUsername(anyString())).thenReturn(true);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            authService.register(registerRequest);
        });

        assertEquals("Username đã được sử dụng", exception.getMessage());
        verify(userRepository, never()).save(any(Users.class));
    }

    @Test
    @DisplayName("Register - Failed: Email đã tồn tại")
    void testRegister_EmailExists() {
        when(userRepository.existsByEmail(anyString())).thenReturn(true);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            authService.register(registerRequest);
        });

        assertEquals("Email đã được sử dụng", exception.getMessage());
        verify(userRepository, never()).save(any(Users.class));
    }

    @Test
    @DisplayName("Register - Failed: Role USER không tồn tại")
    void testRegister_RoleNotFound() {
        when(userRepository.existsByUsername(anyString())).thenReturn(false);
        when(userRepository.existsByEmail(anyString())).thenReturn(false);
        when(roleRepository.findByName("ROLE_USER")).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            authService.register(registerRequest);
        });

        assertEquals("Role không tồn tại", exception.getMessage());
        verify(userRepository, never()).save(any(Users.class));
    }

    @Test
    @DisplayName("Login - Success")
    void testLogin_Success() {
        when(userRepository.findByUsername(anyString())).thenReturn(Optional.of(testUser));
        when(passwordEncoder.matches(anyString(), anyString())).thenReturn(true);
        when(jwtHelper.generateAccessToken(anyString(), anySet())).thenReturn("access-token-123");
        when(refreshTokenService.createRefreshToken(any(Users.class))).thenReturn(refreshToken);

        LoginResponse response = authService.login(loginRequest);

        assertNotNull(response);
        assertEquals("access-token-123", response.getAccessToken());
        assertEquals("refresh-token-123", response.getRefreshToken());
        verify(refreshTokenService, times(1)).createRefreshToken(any(Users.class));
    }

    @Test
    @DisplayName("Login - Failed: Username không tồn tại")
    void testLogin_UserNotFound() {
        when(userRepository.findByUsername(anyString())).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            authService.login(loginRequest);
        });

        assertEquals("Tên đăng nhập hoặc mật khẩu không đúng", exception.getMessage());
        verify(jwtHelper, never()).generateAccessToken(anyString(), anySet());
    }

    @Test
    @DisplayName("Login - Failed: Password sai")
    void testLogin_WrongPassword() {
        when(userRepository.findByUsername(anyString())).thenReturn(Optional.of(testUser));
        when(passwordEncoder.matches(anyString(), anyString())).thenReturn(false);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            authService.login(loginRequest);
        });

        assertEquals("Tên đăng nhập hoặc mật khẩu không đúng", exception.getMessage());
        verify(jwtHelper, never()).generateAccessToken(anyString(), anySet());
    }

    @Test
    @DisplayName("Refresh Token - Success")
    void testRefreshToken_Success() {
        when(refreshTokenService.verifyRefreshToken(anyString())).thenReturn(refreshToken);
        when(jwtHelper.generateAccessToken(anyString(), anySet())).thenReturn("new-access-token");
        when(refreshTokenService.createRefreshToken(any(Users.class))).thenReturn(refreshToken);

        LoginResponse response = authService.refreshToken("refresh-token-123");

        assertNotNull(response);
        assertEquals("new-access-token", response.getAccessToken());
        assertEquals("refresh-token-123", response.getRefreshToken());
        verify(refreshTokenService, times(1)).createRefreshToken(any(Users.class));
    }

    @Test
    @DisplayName("Refresh Token - Failed")
    void testRefreshToken_InvalidToken() {
        when(refreshTokenService.verifyRefreshToken(anyString()))
            .thenThrow(new RuntimeException("RefreshToken không tồn tại"));

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            authService.refreshToken("invalid-token");
        });

        assertEquals("RefreshToken không tồn tại", exception.getMessage());
        verify(jwtHelper, never()).generateAccessToken(anyString(), anySet());
    }

    @Test
    @DisplayName("Logout - Success")
    void testLogout_Success() {
        when(refreshTokenService.verifyRefreshToken(anyString())).thenReturn(refreshToken);

        authService.logout("refresh-token-123");

        verify(refreshTokenService, times(1)).deleteRefreshToken(any(RefreshToken.class));
    }

    @Test
    @DisplayName("Logout - Failed")
    void testLogout_TokenNotFound() {
        when(refreshTokenService.verifyRefreshToken(anyString()))
            .thenThrow(new RuntimeException("RefreshToken không tồn tại"));

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            authService.logout("invalid-token");
        });

        assertEquals("RefreshToken không tồn tại", exception.getMessage());
        verify(refreshTokenService, never()).deleteRefreshToken(any(RefreshToken.class));
    }

    @Test
    @DisplayName("Get Current User - Success")
    void testGetCurrentUser_Success() {
        when(userRepository.findByUsername(anyString())).thenReturn(Optional.of(testUser));

        UserDTO result = authService.getCurrentUser("testuser@gmail.com");

        assertNotNull(result);
        assertEquals("testuser@gmail.com", result.getUsername());
        assertEquals("testuser@gmail.com", result.getEmail());
        assertEquals(1L, result.getId());
    }

    @Test
    @DisplayName("Get Current User - Failed")
    void testGetCurrentUser_UserNotFound() {
        when(userRepository.findByUsername(anyString())).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            authService.getCurrentUser("unknown@gmail.com");
        });

        assertEquals("Người dùng không tồn tại", exception.getMessage());
    }

    @Test
    @DisplayName("Change Password - Success")
    void testChangePassword_Success() {
        ChangePasswordRequest request = new ChangePasswordRequest();
        request.setOldPassword("password123");
        request.setNewPassword("newPassword123");

        when(userRepository.findByUsername(anyString())).thenReturn(Optional.of(testUser));
        when(passwordEncoder.matches("password123", testUser.getPassword())).thenReturn(true);
        when(passwordEncoder.encode("newPassword123")).thenReturn("$2a$10$newEncodedPassword");

        authService.changePassword("testuser@gmail.com", request);

        verify(userRepository, times(1)).save(any(Users.class));
        verify(passwordEncoder, times(1)).encode("newPassword123");
    }

    @Test
    @DisplayName("Change Password - Failed: Mật khẩu cũ sai")
    void testChangePassword_WrongOldPassword() {
        ChangePasswordRequest request = new ChangePasswordRequest();
        request.setOldPassword("wrongPassword");
        request.setNewPassword("newPassword123");

        when(userRepository.findByUsername(anyString())).thenReturn(Optional.of(testUser));
        when(passwordEncoder.matches("wrongPassword", testUser.getPassword())).thenReturn(false);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            authService.changePassword("testuser@gmail.com", request);
        });

        assertEquals("Mật khẩu cũ không đúng", exception.getMessage());
        verify(userRepository, never()).save(any(Users.class));
    }

    @Test
    @DisplayName("Change Password - Failed")
    void testChangePassword_UserNotFound() {
        ChangePasswordRequest request = new ChangePasswordRequest();
        request.setOldPassword("password123");
        request.setNewPassword("newPassword123");

        when(userRepository.findByUsername(anyString())).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            authService.changePassword("unknown@gmail.com", request);
        });

        assertEquals("Người dùng không tồn tại", exception.getMessage());
        verify(userRepository, never()).save(any(Users.class));
    }
}
