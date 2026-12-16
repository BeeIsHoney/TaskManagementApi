package org.example.testmanagementapi.dao;

import org.example.testmanagementapi.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProjectDao extends JpaRepository<Project,Long> {
    List<Project> findAllByOwner_Id(Long ownerId);
    Optional<Project> findByIdAndOwner_Id(Long id, Long ownerId);
}
