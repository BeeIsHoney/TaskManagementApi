package org.example.testmanagementapi.dao;

import org.example.testmanagementapi.entity.Tasks;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TasksDao extends JpaRepository<Tasks,Long> {

    List<Tasks> findAllByProject_id(Long projectId);
    boolean existsByProject_id(Long id);
    List<Tasks> findAllByProject_Owner_Id(Long ownerId);
    Optional<Tasks> findByIdAndProject_Owner_Id(Long id, Long ownerId);
}
