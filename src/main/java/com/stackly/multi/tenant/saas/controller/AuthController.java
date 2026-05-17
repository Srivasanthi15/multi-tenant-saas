package com.stackly.multi.tenant.saas.controller;

import com.stackly.multi.tenant.saas.dto.LoginRequestDto;
import com.stackly.multi.tenant.saas.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping ("auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public Map<String, String> login(
            @Valid @RequestBody LoginRequestDto loginRequestDto) {

        String token = authService.login(loginRequestDto);

        Map<String, String> response = new HashMap<>();

        response.put("token", token);

        return response;
    }
}
