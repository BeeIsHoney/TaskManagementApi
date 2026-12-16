package org.example.testmanagementapi.service;

import lombok.RequiredArgsConstructor;
import org.example.testmanagementapi.Mapper.ProjectMapper;
import org.example.testmanagementapi.dao.ProjectDao;
import org.example.testmanagementapi.dao.TasksDao;
import org.example.testmanagementapi.dto.CreateProjectRequest;
import org.example.testmanagementapi.dto.ProjectResponse;
import org.example.testmanagementapi.dto.UpdateProjectRequest;
import org.example.testmanagementapi.entity.AppUser;
import org.example.testmanagementapi.entity.Project;
import org.example.testmanagementapi.entity.Role;
import org.example.testmanagementapi.exception.ProjectHasTaskException;
import org.example.testmanagementapi.exception.ProjectNotFoundException;
import org.springframework.security.core.Authentication;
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
    private final CurrentUserService currentUserService;

    @Transactional
    public ProjectResponse createProject(CreateProjectRequest request, Authentication authentication) {
        AppUser user = currentUserService.requireUser(authentication);
        Project project = ProjectMapper.toEntity(request);
        project.setOwner(user);
        return ProjectMapper.toResponse(projectDao.save(project));
    }

    @Transactional(readOnly = true)
    public Project findProjectById(Long id, Authentication authentication) {
        AppUser user = currentUserService.requireUser(authentication);
        Optional<Project> project = Role.ADMIN.equals(user.getRole())
                ? projectDao.findById(id)
                : projectDao.findByIdAndOwner_Id(id, user.getId());

        return project.orElseThrow(() -> new ProjectNotFoundException("Can't find Project"));
    }

    @Transactional(readOnly = true)
    public ProjectResponse getProjectById(Long id, Authentication authentication) {
        return ProjectMapper.toResponse(findProjectById(id, authentication));
    }

    @Transactional(readOnly = true)
    public List<ProjectResponse> findAllProject(Authentication authentication) {
        AppUser user = currentUserService.requireUser(authentication);
        List<Project> projects = Role.ADMIN.equals(user.getRole())
                ? projectDao.findAll()
                : projectDao.findAllByOwner_Id(user.getId());

        return ProjectMapper.toResponseList(projects);
    }

    @Transactional
    public ProjectResponse editProject(Long id, UpdateProjectRequest request, Authentication authentication) {
        Project existProject = findProjectById(id, authentication);

        if (request.name() != null) {
            existProject.setName(request.name());
        }
        if (request.description() != null) {
            existProject.setDescription(request.description());
        }
        existProject.setUpdatedAt(LocalDateTime.now());

        return ProjectMapper.toResponse(projectDao.save(existProject));
    }

    @Transactional
    public void deleteProject(Long id, Authentication authentication) {
        Project del = findProjectById(id, authentication);
        if (tasksDao.existsByProject_id(id)) {
            throw new ProjectHasTaskException("Cannot delete project while tasks exist");
        }
        projectDao.delete(del);
    }
}
