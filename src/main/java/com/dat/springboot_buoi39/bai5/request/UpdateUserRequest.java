package com.dat.springboot_buoi39.bai5.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class UpdateUserRequest {
    private String username;
    @Email(message = "Email không hợp lệ")
    private String email;
    private Boolean enabled;
    private Set<Long> roleIds;
}
