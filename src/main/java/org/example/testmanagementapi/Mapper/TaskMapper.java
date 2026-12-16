package org.example.testmanagementapi.Mapper;

import org.example.testmanagementapi.dto.CreateTaskRequest;
import org.example.testmanagementapi.dto.TaskResponse;
import org.example.testmanagementapi.entity.Tasks;
import org.springframework.scheduling.config.Task;

import java.util.List;

public class TaskMapper {

    public static TaskResponse response(Tasks task){
        return  new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getTaskStatus(),
                task.getTaskPriority(),
                task.getDueDate(),
                task.getProject().getId(),
                task.getCreatedAt(),
                task.getUpdatedAt()
        );
    }

    public static Tasks toEntity(CreateTaskRequest request){
      return  new Tasks(
                request.title(),
                request.description(),
                request.priority(),
                request.dueDate()
        );
    }

    public static List<TaskResponse> responseList(List<Tasks> tasks){
        return tasks
                .stream()
                .map(TaskMapper::response)
                .toList();
    }
}
