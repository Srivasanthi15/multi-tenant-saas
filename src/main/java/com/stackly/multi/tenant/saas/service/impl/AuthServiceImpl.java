package com.stackly.multi.tenant.saas.service.impl;

import com.stackly.multi.tenant.saas.dto.LoginRequestDto;
import com.stackly.multi.tenant.saas.entity.User;
import com.stackly.multi.tenant.saas.repository.UserRepository;
import com.stackly.multi.tenant.saas.service.AuthService;
import com.stackly.multi.tenant.saas.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final JwtUtil jwtUtil;


    @Override
    public String login(LoginRequestDto loginRequestDto) {
        User user = (User) userRepository
                .findByUsername(loginRequestDto.getUsername())
                .orElseThrow(() ->
                        new RuntimeException("Invalid username or password")
                );

        boolean passwordMatches = passwordEncoder.matches(
                loginRequestDto.getPassword(),
                user.getPassword()
        );

        if (!passwordMatches) {
            throw new RuntimeException("Invalid username or password");
        }

        return jwtUtil.generateToken(user.getUsername());
    }

}
