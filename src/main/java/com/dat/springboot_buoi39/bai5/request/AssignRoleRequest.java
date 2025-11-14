package com.dat.springboot_buoi39.bai5.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class AssignRoleRequest {
    @NotNull(message = "Role IDs không được null")
    private Set<Long> roleIds;
}
