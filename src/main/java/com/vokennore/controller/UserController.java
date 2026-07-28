package com.vokennore.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.vokennore.dto.UserDto;
import com.vokennore.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import java.util.Map;

@Controller
public class UserController extends BaseController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService, ObjectMapper objectMapper) {
        super(objectMapper);
        this.userService = userService;
    }

    public String create(UserDto dto) {
        return toJson(userService.create(dto));
    }

    public String getById(Integer userId) {
        return toJson(userService.getById(userId));
    }

    public String getAll() {
        return toJson(userService.getAll());
    }

    public String update(Integer userId, UserDto dto) {
        return toJson(userService.update(userId, dto));
    }

    public String delete(Integer userId) {
        userService.delete(userId);
        return toJson(Map.of("status", "deleted", "userId", userId));
    }
}