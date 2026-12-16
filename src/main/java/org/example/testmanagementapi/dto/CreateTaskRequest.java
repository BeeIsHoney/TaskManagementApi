package org.example.testmanagementapi.dto;

import jakarta.validation.constraints.NotBlank;
import org.example.testmanagementapi.entity.TaskPriority;

import java.time.LocalDate;

public record CreateTaskRequest(@NotBlank String title, String description, TaskPriority  priority, LocalDate dueDate) {
}
