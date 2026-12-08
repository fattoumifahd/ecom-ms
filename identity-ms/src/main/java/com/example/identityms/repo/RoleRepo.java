package com.example.identityms.repo;

import com.example.identityms.model.Role;
import com.example.identityms.model.enums.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepo extends JpaRepository<Role,Long> {
    Role findByName(UserRole name);
}
