package org.example.testmanagementapi.dto;

import org.example.testmanagementapi.entity.TaskPriority;
import org.example.testmanagementapi.entity.TaskStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record TaskResponse(Long id, String title, String description, TaskStatus taskStatus, TaskPriority taskPriority,
                           LocalDate dueDate, Long projectId, LocalDateTime createdAt,LocalDateTime updateAt) {
}
