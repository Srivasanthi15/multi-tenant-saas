package com.stackly.multi.tenant.saas.service.impl;

import com.stackly.multi.tenant.saas.dto.ProjectDto;
import com.stackly.multi.tenant.saas.entity.Project;
import com.stackly.multi.tenant.saas.exception.ResourceNotFoundException;
import com.stackly.multi.tenant.saas.repository.ProjectRepository;
import com.stackly.multi.tenant.saas.service.ProjectService;
import com.stackly.multi.tenant.saas.tenant.TenantContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;

    @Override
    public Project createProject(ProjectDto projectDto) {

        String tenantId = TenantContext.getTenant();

        Project project = Project.builder()
                .projectName(projectDto.getProjectName())
                .description(projectDto.getDescription())
                .tenantId(tenantId)
                .build();

        return projectRepository.save(project);
    }

    @Override
    public List<Project> getAllProjects() {

        String tenantId = TenantContext.getTenant();

        return projectRepository.findByTenantId(tenantId);
    }

    @Override
    public Project updateProject(Long id, ProjectDto projectDto) {
        String tenantId = TenantContext.getTenant();

        Project project = projectRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Project not found")
                );

        if (!project.getTenantId().equals(tenantId)) {
            throw new RuntimeException("Access denied");
        }

        project.setProjectName(projectDto.getProjectName());
        project.setDescription(projectDto.getDescription());

        return projectRepository.save(project);
    }

    @Override
    public void deleteProject(Long id) {

        String tenantId = TenantContext.getTenant();

        Project project = projectRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Project not found")
                );

        if (!project.getTenantId().equals(tenantId)) {
            throw new RuntimeException("Access denied");
        }

        projectRepository.delete(project);
    }
}
