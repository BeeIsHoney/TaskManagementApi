package org.example.testmanagementapi.dto;

import org.example.testmanagementapi.entity.Role;

public record UserResponse(
        Long id,
        String userName,
        String email,
        Role role) {
}
