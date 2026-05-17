package com.stackly.multi.tenant.saas.controller;

import com.stackly.multi.tenant.saas.dto.ProjectDto;
import com.stackly.multi.tenant.saas.entity.Project;
import com.stackly.multi.tenant.saas.service.ProjectService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("project")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

     @PostMapping
     public Project createProject(@Valid @RequestBody ProjectDto projectDto) {

         return projectService.createProject(projectDto);

     }

     @GetMapping
    public List<Project> getAllProjects(){
         return projectService.getAllProjects();
     }

     @PutMapping("/{id}")
    public Project updateProject(@Valid @PathVariable Long id, @RequestBody ProjectDto projectDto){
         return projectService.updateProject(id,projectDto);
     }

     @DeleteMapping("/{id}")
    public String deleteProject (@PathVariable Long id){
            projectService.deleteProject(id);
            return "Project Deleted Successfully";
     }
}
