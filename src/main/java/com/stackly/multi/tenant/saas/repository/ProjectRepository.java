package com.stackly.multi.tenant.saas.repository;

import com.stackly.multi.tenant.saas.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProjectRepository extends JpaRepository<Project,Long> {
    List<Project> findByTenantId(String tenantId);
}
