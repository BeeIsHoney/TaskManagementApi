package org.example.testmanagementapi.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Tasks {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank
    private String title;
    private String description;
    @Enumerated(EnumType.STRING)
    private TaskStatus taskStatus = TaskStatus.TODO;
    @Enumerated(EnumType.STRING)
    private TaskPriority taskPriority = TaskPriority.MEDIUM;
    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt;
    private LocalDate dueDate;
    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    public Tasks(String title, String description, TaskPriority taskPriority,  LocalDate dueDate) {
        this.title = title;
        this.description = description;
        this.taskPriority = taskPriority;
        this.dueDate = dueDate;
    }
}
