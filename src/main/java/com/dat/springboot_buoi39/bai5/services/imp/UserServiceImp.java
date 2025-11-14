package com.dat.springboot_buoi39.bai5.services.imp;

import com.dat.springboot_buoi39.bai5.dto.UserDTO;
import com.dat.springboot_buoi39.bai5.entity.Role;
import com.dat.springboot_buoi39.bai5.entity.Users;
import com.dat.springboot_buoi39.bai5.exceptions.ConflictException;
import com.dat.springboot_buoi39.bai5.exceptions.ResourceNotFoundException;
import com.dat.springboot_buoi39.bai5.mapper.UserMapper;
import com.dat.springboot_buoi39.bai5.repository.RoleRepository;
import com.dat.springboot_buoi39.bai5.repository.UserRepository;
import com.dat.springboot_buoi39.bai5.request.AssignRoleRequest;
import com.dat.springboot_buoi39.bai5.request.CreateUserRequest;
import com.dat.springboot_buoi39.bai5.request.UpdateUserRequest;
import com.dat.springboot_buoi39.bai5.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;

@Service
public class UserServiceImp implements UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private RoleRepository roleRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Override
    public Page<UserDTO> getAllUsers(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return userRepository.findAll(pageable).map(UserMapper::toUserDTO);
    }

    @Override
    public UserDTO getUserById(Long id) {
        Users user = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User không tồn tại"));
        return UserMapper.toUserDTO(user);
    }

    @Override
    @Transactional
    public UserDTO createUser(CreateUserRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new ConflictException("Email đã được sử dụng");
        }

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new ConflictException("Username đã được sử dụng");
        }

        Users user = new Users();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEnabled(request.getEnabled());
        Set<Role> roles = new HashSet<>();
        for(Long roleId : request.getRoleIds()){
            Role role = roleRepository.findById(roleId)
                    .orElseThrow(() -> new ResourceNotFoundException("Role với id " + roleId + " không tồn tại"));
            roles.add(role);
        }
        user.setRoles(roles);
        Users savedUser = userRepository.save(user);
        return UserMapper.toUserDTO(savedUser);
    }

    @Override
    @Transactional
    public UserDTO updateUser(Long id, UpdateUserRequest request) {
        Users user = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User không tồn tại"));
        if (request.getUsername()!=null&& !request.getUsername().isEmpty()){
            if(userRepository.existsByUsername(request.getUsername())){
                throw new ConflictException("Username đã được sử dụng");
            }
            user.setUsername(request.getUsername());
        }
        if (request.getEmail()!=null && !request.getEmail().isEmpty()){
            if(userRepository.existsByEmail(request.getEmail())){
                throw new ConflictException("Email đã được sử dụng");
            }
            user.setEmail(request.getEmail());
        }
        if(request.getEnabled()!=null){
            user.setEnabled(request.getEnabled());
        }
        if(request.getRoleIds()!=null && !request.getRoleIds().isEmpty()){
            Set<Role> roles = new HashSet<>();
            for(Long roleId : request.getRoleIds()){
                Role role = roleRepository.findById(roleId)
                        .orElseThrow(() -> new ResourceNotFoundException("Role ID" + roleId + " không tồn tại"));
                roles.add(role);
            }
            user.setRoles(roles);
        }
        Users updatedUser = userRepository.save(user);
        return UserMapper.toUserDTO(updatedUser);
    }

    @Override
    @Transactional
    public void deleteUser(Long id) {
        Users user = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User không tồn tại"));
        userRepository.delete(user);
    }

    @Override
    @Transactional
    public UserDTO assignRoles(Long id, AssignRoleRequest request) {
        Users user = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User không tồn tại"));
        Set<Role> roles = new HashSet<>();
        for(Long roleId : request.getRoleIds()){
            Role role = roleRepository.findById(roleId)
                    .orElseThrow(() -> new ResourceNotFoundException("Role ID" + roleId + " không tồn tại"));
            roles.add(role);
        }
        user.setRoles(roles);
        Users updatedUser = userRepository.save(user);
        return UserMapper.toUserDTO(updatedUser);
    }
}
