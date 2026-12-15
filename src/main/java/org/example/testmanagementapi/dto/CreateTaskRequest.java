package org.example.testmanagementapi.dto;

import org.example.testmanagementapi.entity.TaskPriority;

import java.time.LocalDate;

public record CreateTaskRequest(String title, String description, TaskPriority  priority, LocalDate dueDate) {
}
