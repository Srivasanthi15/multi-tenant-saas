package com.stackly.multi.tenant.saas.controller;

import com.stackly.multi.tenant.saas.dto.TenantDto;
import com.stackly.multi.tenant.saas.entity.Tenant;
import com.stackly.multi.tenant.saas.service.TenantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("tenant")
@RequiredArgsConstructor
public class TenantController {

    @Autowired
    private final TenantService tenantService;

    @PostMapping
    public Tenant createTenant (@Valid @RequestBody TenantDto tenantDto){
        return tenantService.createTenant(tenantDto);
    }

    @GetMapping
    public List<Tenant> getAllTenant(){
        return tenantService.getAllTenants();
    }
}
