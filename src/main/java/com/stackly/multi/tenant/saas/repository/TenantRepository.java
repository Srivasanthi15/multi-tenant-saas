package com.stackly.multi.tenant.saas.repository;

import com.stackly.multi.tenant.saas.entity.Tenant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TenantRepository extends JpaRepository<Tenant, Long> {
}
