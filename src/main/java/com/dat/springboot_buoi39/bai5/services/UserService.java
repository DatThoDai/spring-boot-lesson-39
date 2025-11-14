package com.dat.springboot_buoi39.bai5.services;

import com.dat.springboot_buoi39.bai5.dto.UserDTO;
import com.dat.springboot_buoi39.bai5.request.AssignRoleRequest;
import com.dat.springboot_buoi39.bai5.request.CreateUserRequest;
import com.dat.springboot_buoi39.bai5.request.UpdateUserRequest;
import org.springframework.data.domain.Page;

public interface UserService {
    Page<UserDTO> getAllUsers(int page, int size);
    UserDTO getUserById(Long id);
    UserDTO createUser(CreateUserRequest request);
    UserDTO updateUser(Long id, UpdateUserRequest request);
    void deleteUser(Long id);
    UserDTO assignRoles(Long id, AssignRoleRequest request);
}
