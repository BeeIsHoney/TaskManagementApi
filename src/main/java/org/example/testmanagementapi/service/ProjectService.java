package org.example.testmanagementapi.service;

import lombok.RequiredArgsConstructor;
import org.example.testmanagementapi.Mapper.ProjectMapper;
import org.example.testmanagementapi.dao.ProjectDao;
import org.example.testmanagementapi.dto.CreateProjectRequest;
import org.example.testmanagementapi.dto.ProjectResponse;
import org.example.testmanagementapi.dto.UpdateProjectRequest;
import org.example.testmanagementapi.entity.Project;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectDao projectDao;

    public ProjectResponse createProject(CreateProjectRequest request){
        Project project = ProjectMapper.toEntity(request);
        Project savedProject = projectDao.save(project);
        return ProjectMapper.toResponse(savedProject);

    }
    public Project findProjectById(Long id){
        return projectDao.findById(id).orElseThrow(() -> new RuntimeException("Can't find id"));
    }

    public ProjectResponse getProjectById(Long id){
        Project project = projectDao.findById(id).orElseThrow(() -> new RuntimeException("Can't find id"));
        return ProjectMapper.toResponse(project);
    }

    public List<ProjectResponse> findAllProject(){
        return ProjectMapper.toResponseList(projectDao.findAll());
    }

    public ProjectResponse editProject(Long id, UpdateProjectRequest request){
        Project existProject = findProjectById(id);
        if(request.name() != null){
            existProject.setName(request.name());
        }
        if(request.description() != null){
            existProject.setDescription(request.description());
        }
        existProject.setUpdatedAt(LocalDateTime.now());
        Project savedProject = projectDao.save(existProject);
        return ProjectMapper.toResponse(savedProject);
    }

    public void deleteProject(Long id){
        Project del = findProjectById(id);
        projectDao.delete(del);
    }
}
