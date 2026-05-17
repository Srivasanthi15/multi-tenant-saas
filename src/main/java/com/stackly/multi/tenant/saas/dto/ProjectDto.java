package com.stackly.multi.tenant.saas.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProjectDto {

    @NotBlank(message = "Project name is required")
    private String projectName;

    private String description;
}
