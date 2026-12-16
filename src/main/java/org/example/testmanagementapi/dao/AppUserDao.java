package org.example.testmanagementapi.dao;

import org.example.testmanagementapi.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppUserDao extends JpaRepository<AppUser,Long> {

    AppUser findByUserName(String name);
    boolean existsByUserName(String username);
    boolean existsByEmail(String email);
}
