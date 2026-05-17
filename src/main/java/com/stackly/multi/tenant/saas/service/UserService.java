package com.stackly.multi.tenant.saas.service;

import com.stackly.multi.tenant.saas.dto.UserDto;
import com.stackly.multi.tenant.saas.entity.User;

import java.util.List;

public interface UserService {

    User createUser (UserDto userDto);

    List<User> getAllUsers();
}
