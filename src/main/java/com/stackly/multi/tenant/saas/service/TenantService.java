package com.stackly.multi.tenant.saas.service;

import com.stackly.multi.tenant.saas.dto.TenantDto;
import com.stackly.multi.tenant.saas.entity.Tenant;

import java.util.List;

public interface TenantService {
    Tenant createTenant (TenantDto tenantDto);

    List<Tenant> getAllTenants();
}
