package com.stackly.multi.tenant.saas.repository;

import com.stackly.multi.tenant.saas.entity.User;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<Object> findByUsername(@NotBlank(message = "Username is required") String username);
}
