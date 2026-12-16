package org.example.testmanagementapi.dto;

import jakarta.validation.constraints.NotNull;
import org.example.testmanagementapi.entity.TaskPriority;

import java.time.LocalDate;

public record CreateTaskRequest(@NotNull String title, String description, TaskPriority  priority, LocalDate dueDate) {
}
