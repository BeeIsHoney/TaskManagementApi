package org.example.testmanagementapi.dto;

import org.example.testmanagementapi.entity.TaskPriority;
import org.example.testmanagementapi.entity.TaskStatus;

import java.time.LocalDate;

public record UpdateTaskRequest(String title, String description, TaskStatus taskStatus, TaskPriority taskPriority,
                                LocalDate dueDate) {
}

