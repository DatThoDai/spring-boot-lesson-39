package com.dat.springboot_buoi39.bai5.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Set;

@Getter
@Setter
public class UserDTO {
    private Long id;
    private String username;
    private String email;
    private Boolean enabled;
    private Set<String> roles;
}
