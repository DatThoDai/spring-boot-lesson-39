package com.dat.springboot_buoi39.bai5.repository;

import com.dat.springboot_buoi39.bai5.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role,Long> {
    Optional<Role> findByName(String name);
}
