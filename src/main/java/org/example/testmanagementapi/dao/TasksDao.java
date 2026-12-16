package org.example.testmanagementapi.dao;

import org.example.testmanagementapi.entity.Tasks;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TasksDao extends JpaRepository<Tasks,Long> {
}
