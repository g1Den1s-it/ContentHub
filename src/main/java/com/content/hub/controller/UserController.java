package com.content.hub.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.content.hub.repository.User;
import com.content.hub.service.UserService;


@Controller
@RequestMapping(name = "user")
public class UserController {
    private final UserService userService;
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("create/")
    public User createUser(@RequestBody User user){
        return userService.save(user);
    }
}
