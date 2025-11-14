package com.dat.springboot_buoi39.bai5.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ChangePasswordRequest {
    @NotBlank(message = "Old password không được để trống")
    private String oldPassword;
    @NotBlank(message = "New password không được để trống")
    private String newPassword;
}
