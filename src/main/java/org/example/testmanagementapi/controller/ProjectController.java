package org.example.testmanagementapi.controller;


import lombok.RequiredArgsConstructor;
import org.example.testmanagementapi.Mapper.ProjectMapper;
import org.example.testmanagementapi.dto.CreateProjectRequest;
import org.example.testmanagementapi.dto.ProjectResponse;
import org.example.testmanagementapi.dto.UpdateProjectRequest;
import org.example.testmanagementapi.entity.Project;
import org.example.testmanagementapi.service.ProjectService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    @PostMapping("/project")
    public ResponseEntity<ProjectResponse> createProject(@RequestBody CreateProjectRequest request){
        ProjectResponse projectResponse = projectService.createProject(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(projectResponse);
    }

    @GetMapping("/project/{id}")
    public ResponseEntity<ProjectResponse> findById(@PathVariable Long id){
        ProjectResponse projectResponse = projectService.getProjectById(id);
        return ResponseEntity.status(HttpStatus.FOUND).body(projectResponse);
    }

    @GetMapping("/project/projects")
    public ResponseEntity<List<ProjectResponse>> findAll(){
        List<ProjectResponse> projects = projectService.findAllProject();
        return ResponseEntity.status(HttpStatus.FOUND).body(projects);
    }

    @PatchMapping("/project/edit/{id}")
    public ResponseEntity<ProjectResponse> editProject(@PathVariable Long id, @RequestBody UpdateProjectRequest request){

        ProjectResponse projectResponse = projectService.editProject(id,request);

        return ResponseEntity.status(HttpStatus.OK).body(projectResponse);
    }

    @DeleteMapping("/project/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable Long id){
        projectService.deleteProject(id);
        return ResponseEntity.noContent().build();
    }


}
