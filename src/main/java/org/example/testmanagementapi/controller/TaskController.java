package org.example.testmanagementapi.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.testmanagementapi.Mapper.TaskMapper;
import org.example.testmanagementapi.dto.CreateTaskRequest;
import org.example.testmanagementapi.dto.TaskResponse;
import org.example.testmanagementapi.dto.UpdateTaskRequest;
import org.example.testmanagementapi.entity.Tasks;
import org.example.testmanagementapi.service.TasksService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TasksService tasksService;

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> findById(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(tasksService.getById(id));
    }

    @GetMapping("/project/{id}")
    public ResponseEntity<List<TaskResponse>> findByProjectId(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(tasksService.findByProjectId(id));
    }

    @GetMapping
    public ResponseEntity<List<TaskResponse>> findAll(){
        return ResponseEntity.status(HttpStatus.OK).body(tasksService.getAllTask());
    }

    @PostMapping("/{id}")
    public ResponseEntity<TaskResponse> createTask( @PathVariable Long id ,@RequestBody @Valid CreateTaskRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(tasksService.createTask(id,request));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<TaskResponse> editTask(@PathVariable Long id , @RequestBody @Valid UpdateTaskRequest request){
        return ResponseEntity.status(HttpStatus.OK).body(tasksService.editTask(id,request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id){
        tasksService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }


}
