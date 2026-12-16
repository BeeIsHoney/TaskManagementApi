package org.example.testmanagementapi.dao;

import org.example.testmanagementapi.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AppUserDao extends JpaRepository<AppUser,Long> {

    Optional<AppUser> findByUserName(String name);
    boolean existsByUserName(String username);
    boolean existsByEmail(String email);
}
