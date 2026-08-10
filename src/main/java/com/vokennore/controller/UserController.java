package com.vokennore.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.vokennore.dto.UserCreateDto;
import com.vokennore.dto.UserDto;
import com.vokennore.entity.Role;
import com.vokennore.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class UserController extends BaseController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService, ObjectMapper objectMapper) {
        super(objectMapper);
        this.userService = userService;
    }

    public String create(UserCreateDto dto) {
        return toJson(userService.create(dto));
    }

    public String getById(Long userId) {
        return toJson(userService.getById(userId));
    }

    public String getAll() {
        return toJson(userService.getAll());
    }

    public String update(Long userId, UserDto dto) {
        return toJson(userService.update(userId, dto));
    }

    public void delete(Long userId) {
        userService.delete(userId);
    }

    public String getByRole(Role role) {
        return toJson(userService.getByRole(role));
    }

    public String countSubscriptionsAsStudent(Long userId) {
        return toJson(userService.countSubscriptionsAsStudent(userId));
    }
}
