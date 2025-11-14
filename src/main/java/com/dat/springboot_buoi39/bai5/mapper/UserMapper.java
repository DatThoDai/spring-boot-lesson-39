package com.dat.springboot_buoi39.bai5.mapper;

import com.dat.springboot_buoi39.bai5.dto.UserDTO;
import com.dat.springboot_buoi39.bai5.entity.Users;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class UserMapper {
    public static UserDTO toUserDTO(Users user){
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        dto.setEnabled(user.getEnabled());
        dto.setRoles(user.getRoles().stream().map(role -> role.getName()).collect(Collectors.toSet()));
        return dto;
    }

    public static UserDTO toUserDTOWithoutRoles(Users user){
        return toUserDTO(user);
    }
}
