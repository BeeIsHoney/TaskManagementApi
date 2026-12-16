package org.example.testmanagementapi.service;

import lombok.RequiredArgsConstructor;
import org.example.testmanagementapi.Mapper.TaskMapper;
import org.example.testmanagementapi.dao.TasksDao;
import org.example.testmanagementapi.dto.CreateTaskRequest;
import org.example.testmanagementapi.dto.TaskResponse;
import org.example.testmanagementapi.dto.UpdateTaskRequest;
import org.example.testmanagementapi.entity.AppUser;
import org.example.testmanagementapi.entity.Project;
import org.example.testmanagementapi.entity.Role;
import org.example.testmanagementapi.entity.Tasks;
import org.example.testmanagementapi.exception.TaskNotFoundException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TasksService {

    private final TasksDao taskDao;
    private final ProjectService projectService;
    private final CurrentUserService currentUserService;

    @Transactional
    public TaskResponse createTask(Long projectId, CreateTaskRequest request, Authentication authentication) {
        Project project = projectService.findProjectById(projectId, authentication);
        Tasks tasks = TaskMapper.toEntity(request);
        tasks.setProject(project);
        return TaskMapper.response(taskDao.save(tasks));
    }

    @Transactional(readOnly = true)
    public List<TaskResponse> findByProjectId(Long id, Authentication authentication) {
        projectService.findProjectById(id, authentication);
        return TaskMapper.responseList(taskDao.findAllByProject_id(id));
    }

    private Tasks findById(Long id, Authentication authentication) {
        AppUser user = currentUserService.requireUser(authentication);
        Optional<Tasks> task = Role.ADMIN.equals(user.getRole())
                ? taskDao.findById(id)
                : taskDao.findByIdAndProject_Owner_Id(id, user.getId());

        return task.orElseThrow(() -> new TaskNotFoundException("Can't find task"));
    }

    @Transactional(readOnly = true)
    public TaskResponse getById(Long id, Authentication authentication) {
        return TaskMapper.response(findById(id, authentication));
    }

    @Transactional(readOnly = true)
    public List<TaskResponse> getAllTask(Authentication authentication) {
        AppUser user = currentUserService.requireUser(authentication);
        List<Tasks> tasks = Role.ADMIN.equals(user.getRole())
                ? taskDao.findAll()
                : taskDao.findAllByProject_Owner_Id(user.getId());

        return TaskMapper.responseList(tasks);
    }

    @Transactional
    public TaskResponse editTask(Long id, UpdateTaskRequest request, Authentication authentication) {
        Tasks tasks = findById(id, authentication);

        if (request.title() != null) {
            tasks.setTitle(request.title());
        }
        if (request.description() != null) {
            tasks.setDescription(request.description());
        }
        if (request.taskStatus() != null) {
            tasks.setTaskStatus(request.taskStatus());
        }
        if (request.taskPriority() != null) {
            tasks.setTaskPriority(request.taskPriority());
        }
        if (request.dueDate() != null) {
            tasks.setDueDate(request.dueDate());
        }
        tasks.setUpdatedAt(LocalDateTime.now());

        return TaskMapper.response(taskDao.save(tasks));
    }

    @Transactional
    public void deleteTask(Long id, Authentication authentication) {
        Tasks del = findById(id, authentication);
        taskDao.delete(del);
    }
}
