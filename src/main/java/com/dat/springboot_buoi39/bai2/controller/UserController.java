package com.dat.springboot_buoi39.bai2.controller;

import com.dat.springboot_buoi39.bai2.dto.UserDTO;
import com.dat.springboot_buoi39.bai2.entity.Users;
import com.dat.springboot_buoi39.bai2.services.BaseResponse;
import com.dat.springboot_buoi39.bai2.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
public class UserController {
    @Autowired
    private UserService userService;
    @GetMapping("/profile")
    public ResponseEntity<?> getProfile(Authentication authentication){
        try {
            String username = authentication.getName();
            Users user = userService.getUserProfile(username);
            UserDTO userDTO = new UserDTO();
            userDTO.setId(user.getId());
            userDTO.setUsername(user.getUsername());
            userDTO.setEmail(user.getEmail());
            BaseResponse response = new BaseResponse();
            response.setCode(HttpStatus.OK.value());
            response.setMessage("Lấy thông tin user thành công");
            response.setData(userDTO);
            return ResponseEntity.ok(response);
        }catch (Exception e){
            BaseResponse response = new BaseResponse();
            response.setCode(HttpStatus.UNAUTHORIZED.value());
            response.setMessage(e.getMessage());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED.value()).body(response);
        }
    }
}
