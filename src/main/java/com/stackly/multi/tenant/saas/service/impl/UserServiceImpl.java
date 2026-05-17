package com.stackly.multi.tenant.saas.service.impl;

import com.stackly.multi.tenant.saas.dto.UserDto;
import com.stackly.multi.tenant.saas.entity.User;
import com.stackly.multi.tenant.saas.repository.UserRepository;
import com.stackly.multi.tenant.saas.service.UserService;
import com.stackly.multi.tenant.saas.tenant.TenantContext;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {


    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    @Override
    public User createUser(UserDto userDto) {

        String tenantId = TenantContext.getTenant();

        User user = User.builder()
                .username(userDto.getUsername())
                .email(userDto.getEmail())
                .password(passwordEncoder.encode(userDto.getPassword()))
                .role(userDto.getRole())
                .tenantId(tenantId)
                .build();

        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
