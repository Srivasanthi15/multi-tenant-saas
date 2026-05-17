package com.stackly.multi.tenant.saas.service;

import com.stackly.multi.tenant.saas.dto.LoginRequestDto;

public interface AuthService {
    String login (LoginRequestDto loginRequestDto);
}
