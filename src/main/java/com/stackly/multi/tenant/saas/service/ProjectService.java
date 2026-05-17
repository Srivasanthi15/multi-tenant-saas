package com.stackly.multi.tenant.saas.service;

import com.stackly.multi.tenant.saas.dto.ProjectDto;
import com.stackly.multi.tenant.saas.entity.Project;

import java.util.List;

public interface ProjectService {

    Project createProject(ProjectDto projectDto);

    List<Project> getAllProjects();

    Project updateProject(Long id, ProjectDto projectDto);

    void deleteProject(Long id);
}
