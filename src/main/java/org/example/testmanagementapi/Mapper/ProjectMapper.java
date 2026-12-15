package org.example.testmanagementapi.Mapper;

import org.example.testmanagementapi.dto.CreateProjectRequest;
import org.example.testmanagementapi.dto.ProjectResponse;
import org.example.testmanagementapi.entity.Project;
import org.springframework.security.core.parameters.P;

import java.util.List;

public class ProjectMapper {
    public static ProjectResponse toResponse(Project project){
        return new ProjectResponse(
                project.getId(),
                project.getName(),
                project.getDescription(),
                project.getCreatedAt(),
                project.getUpdatedAt()
        );
    }

    public static Project toEntity(CreateProjectRequest request){
        return new Project(
                request.name(),
                request.description()
                );
    }

    public static List<ProjectResponse> toResponseList(List<Project> projects){
        return  projects.stream()
                .map(ProjectMapper::toResponse)
                .toList();
    }
}
