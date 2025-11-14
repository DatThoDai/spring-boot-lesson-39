package com.dat.springboot_buoi39.bai5.controller;

import com.dat.springboot_buoi39.bai5.dto.UserDTO;
import com.dat.springboot_buoi39.bai5.request.AssignRoleRequest;
import com.dat.springboot_buoi39.bai5.request.CreateUserRequest;
import com.dat.springboot_buoi39.bai5.request.GetUserRequest;
import com.dat.springboot_buoi39.bai5.request.UpdateUserRequest;
import com.dat.springboot_buoi39.bai5.response.BaseResponse;
import com.dat.springboot_buoi39.bai5.services.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/users")
public class AdminController {
    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<?> getAllUsers(GetUserRequest request) {
        BaseResponse baseResponse = new BaseResponse();
        baseResponse.setCode(HttpStatus.OK.value());
        baseResponse.setData(userService.getAllUsers(request.getPage(), request.getSize()));
        baseResponse.setMessage("Lấy danh sách người dùng thành công");
        return ResponseEntity.ok(baseResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getUserById(@PathVariable  Long id) {
        BaseResponse baseResponse = new BaseResponse();
        baseResponse.setCode(HttpStatus.OK.value());
        baseResponse.setData(userService.getUserById(id));
        baseResponse.setMessage("Lấy thông tin người dùng thành công");
        return ResponseEntity.ok(baseResponse);
    }
    @PostMapping
    public ResponseEntity<?> createUser(@Valid @RequestBody CreateUserRequest request){
        UserDTO user = userService.createUser(request);
        BaseResponse baseResponse = new BaseResponse();
        baseResponse.setCode(HttpStatus.CREATED.value());
        baseResponse.setData(user);
        baseResponse.setMessage("Tạo người dùng thành công");
        return ResponseEntity.status(HttpStatus.CREATED).body(baseResponse);
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Long id, @Valid @RequestBody UpdateUserRequest request){
        UserDTO user = userService.updateUser(id, request);
        BaseResponse baseResponse = new BaseResponse();
        baseResponse.setCode(HttpStatus.OK.value());
        baseResponse.setData(user);
        baseResponse.setMessage("Cập nhật người dùng thành công");
        return ResponseEntity.ok(baseResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id){
        userService.deleteUser(id);
        BaseResponse baseResponse = new BaseResponse();
        baseResponse.setCode(HttpStatus.OK.value());
        baseResponse.setMessage("Xóa người dùng thành công");
        return ResponseEntity.ok(baseResponse);
    }

    @PutMapping("/{id}/roles")
    public ResponseEntity<?> assignRoles(@PathVariable Long id, @Valid @RequestBody AssignRoleRequest request){
        UserDTO user = userService.assignRoles(id, request);
        BaseResponse baseResponse = new BaseResponse();
        baseResponse.setCode(HttpStatus.OK.value());
        baseResponse.setData(user);
        baseResponse.setMessage("Gán vai trò cho người dùng thành công");
        return ResponseEntity.ok(baseResponse);
    }
}
