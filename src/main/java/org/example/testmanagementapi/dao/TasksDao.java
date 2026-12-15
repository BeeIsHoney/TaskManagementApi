package org.example.testmanagementapi.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.scheduling.config.Task;

public interface TasksDao extends JpaRepository<Task,Long> {
}
