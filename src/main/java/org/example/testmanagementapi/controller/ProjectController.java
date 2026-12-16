package org.example.testmanagementapi.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.testmanagementapi.dto.CreateProjectRequest;
import org.example.testmanagementapi.dto.ProjectResponse;
import org.example.testmanagementapi.dto.UpdateProjectRequest;
import org.example.testmanagementapi.service.ProjectService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    @PostMapping
    public ResponseEntity<ProjectResponse> createProject(@RequestBody @Valid CreateProjectRequest request, Authentication authentication){
        String userName = authentication.getName();
        return ResponseEntity.status(HttpStatus.CREATED).body(projectService.createProject(request,userName));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjectResponse> findById(@PathVariable Long id){
        ProjectResponse projectResponse = projectService.getProjectById(id);
        return ResponseEntity.status(HttpStatus.OK).body(projectResponse);
    }

    @GetMapping
    public ResponseEntity<List<ProjectResponse>> findAll(){
        List<ProjectResponse> projects = projectService.findAllProject();
        return ResponseEntity.status(HttpStatus.OK).body(projects);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ProjectResponse> editProject(@PathVariable Long id, @RequestBody UpdateProjectRequest request){

        ProjectResponse projectResponse = projectService.editProject(id,request);

        return ResponseEntity.status(HttpStatus.OK).body(projectResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable Long id){
        projectService.deleteProject(id);
        return ResponseEntity.noContent().build();
    }


}
