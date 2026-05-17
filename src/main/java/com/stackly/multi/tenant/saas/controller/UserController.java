package com.stackly.multi.tenant.saas.controller;

import com.stackly.multi.tenant.saas.dto.UserDto;
import com.stackly.multi.tenant.saas.entity.User;
import com.stackly.multi.tenant.saas.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public User createUser(@Valid @RequestBody UserDto userDto) {

        return userService.createUser(userDto);
    }

    @GetMapping
    public List<User> getAllUsers() {

        return userService.getAllUsers();
    }
}
