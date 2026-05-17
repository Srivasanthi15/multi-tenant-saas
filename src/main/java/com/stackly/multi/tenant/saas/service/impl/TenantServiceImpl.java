package com.stackly.multi.tenant.saas.service.impl;

import com.stackly.multi.tenant.saas.dto.TenantDto;
import com.stackly.multi.tenant.saas.entity.Tenant;
import com.stackly.multi.tenant.saas.repository.TenantRepository;
import com.stackly.multi.tenant.saas.service.TenantService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class TenantServiceImpl implements TenantService {

    @Autowired
    private final TenantRepository tenantRepository;

    @Override
    public Tenant createTenant(TenantDto tenantDto) {
        Tenant tenant = Tenant.builder()
                .tenantId(tenantDto.getTenantId())
                .name(tenantDto.getName())
                .active(true)
                .build();
        return tenantRepository.save(tenant);
    }

    @Override
    public List<Tenant> getAllTenants() {
        return tenantRepository.findAll();
    }
}
