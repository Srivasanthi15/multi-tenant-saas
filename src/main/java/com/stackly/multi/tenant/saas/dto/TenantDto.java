package com.stackly.multi.tenant.saas.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class TenantDto {

    @NotBlank(message = "Tenant ID is required")
    private String tenantId;

    @NotBlank(message = "Tenant name is required")
    private String name;
}
