
package com.carboncredit.carbonplatform.controller;

import org.springframework.web.bind.annotation.*;

import com.carboncredit.carbonplatform.entity.User;
import com.carboncredit.carbonplatform.dto.LoginRequest;
import com.carboncredit.carbonplatform.dto.LoginResponse;
import com.carboncredit.carbonplatform.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // User Registration API
    @PostMapping("/register")
    public User registerUser(@RequestBody User user) {
        return userService.registerUser(user);
    }

    // User Login API
    @PostMapping("/login")
    public LoginResponse loginUser(
            @RequestBody LoginRequest request) {

        return userService.loginUser(request);
    }
}
