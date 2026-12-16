package org.example.testmanagementapi.service;

import lombok.RequiredArgsConstructor;
import org.example.testmanagementapi.Mapper.ProjectMapper;
import org.example.testmanagementapi.dao.AppUserDao;
import org.example.testmanagementapi.dao.ProjectDao;
import org.example.testmanagementapi.dao.TasksDao;
import org.example.testmanagementapi.dto.CreateProjectRequest;
import org.example.testmanagementapi.dto.ProjectResponse;
import org.example.testmanagementapi.dto.UpdateProjectRequest;
import org.example.testmanagementapi.entity.AppUser;
import org.example.testmanagementapi.entity.Project;
import org.example.testmanagementapi.exception.ProjectHasTaskException;
import org.example.testmanagementapi.exception.ProjectNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectDao projectDao;
    private final TasksDao tasksDao;
    private final AppUserDao userDao;

    public ProjectResponse createProject(CreateProjectRequest request,String userName){
        AppUser user = userDao.findByUserName(userName).orElseThrow(() -> new RuntimeException("Can't find Username"));
        Project project = ProjectMapper.toEntity(request);
        project.setOwner(user);
        Project savedProject = projectDao.save(project);
        return ProjectMapper.toResponse(savedProject);

    }
    public Project findProjectById(Long id){
      return projectDao.findById(id).orElseThrow(() -> new ProjectNotFoundException("Can't find Project"));
    }

    public ProjectResponse getProjectById(Long id){
        return ProjectMapper.toResponse(findProjectById(id));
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

    @Transactional
    public void deleteProject(Long id){
        Project del = findProjectById(id);
        if(tasksDao.existsByProject_id(id)){
            throw new ProjectHasTaskException("Cannot delete project while tasks exist");
        }
        projectDao.delete(del);
    }
}
