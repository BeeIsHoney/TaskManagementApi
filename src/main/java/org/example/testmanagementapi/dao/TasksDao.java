package org.example.testmanagementapi.dao;

import org.example.testmanagementapi.dto.TaskResponse;
import org.example.testmanagementapi.entity.Tasks;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TasksDao extends JpaRepository<Tasks,Long> {

    List<TaskResponse> findAllByProject_id(Long id);
}
