package org.example.testmanagementapi.dto;

import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

public record ProjectResponse(Long id, @NotBlank String name, String description, LocalDateTime createdAt, LocalDateTime updatedAt) {
}
