package org.example.testmanagementapi.dao;

import org.example.testmanagementapi.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectDao extends JpaRepository<Project,Long> {
}
