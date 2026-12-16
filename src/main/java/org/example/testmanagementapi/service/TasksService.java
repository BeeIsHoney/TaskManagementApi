package org.example.testmanagementapi.service;

import lombok.RequiredArgsConstructor;
import org.example.testmanagementapi.Mapper.TaskMapper;
import org.example.testmanagementapi.dao.TasksDao;
import org.example.testmanagementapi.dto.CreateTaskRequest;
import org.example.testmanagementapi.dto.TaskResponse;
import org.example.testmanagementapi.dto.UpdateTaskRequest;
import org.example.testmanagementapi.entity.Project;
import org.example.testmanagementapi.entity.Tasks;
import org.example.testmanagementapi.exception.TaskNotFoundException;
import org.springframework.scheduling.config.Task;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TasksService {

    private final TasksDao taskDao;
    private final ProjectService projectService;

    @Transactional
    public TaskResponse createTask(Long projectId,CreateTaskRequest request){

        Project project = projectService.findProjectById(projectId);
        Tasks tasks = TaskMapper.toEntity(request);
        tasks.setProject(project);
        Tasks saveTask =  taskDao.save(tasks);
        return TaskMapper.response(saveTask);
    }

    @Transactional(readOnly = true)
    public List<TaskResponse> findByProjectId(Long id){
        return TaskMapper.responseList(
                taskDao.findAllByProject_id(id)
        );
    }

    public Tasks findById(Long id){
        return taskDao.findById(id).orElseThrow(() -> new TaskNotFoundException("Can't find task"));
    }

    public TaskResponse getById(Long id){
        return TaskMapper.response(findById(id));
    }

    public List<TaskResponse> getAllTask(){
        return TaskMapper.responseList(taskDao.findAll());
    }

    public TaskResponse editTask(Long id,UpdateTaskRequest  request){

        Tasks tasks = findById(id);

        if(request.title() != null){
            tasks.setTitle(request.title());
        }

        if(request.description() != null){
            tasks.setDescription(request.description());
        }

        if(request.taskStatus() != null){
            tasks.setTaskStatus(request.taskStatus());
        }

        if(request.taskPriority() != null){
            tasks.setTaskPriority(request.taskPriority());
        }

        if(request.dueDate() != null){
            tasks.setDueDate(request.dueDate());
        }

        tasks.setUpdatedAt(LocalDateTime.now());

        Tasks saveTask = taskDao.save(tasks);

        return TaskMapper.response(saveTask);
    }



    public void deleteTask(Long id){
        Tasks del = findById(id);
        taskDao.delete(del);
    }

}
