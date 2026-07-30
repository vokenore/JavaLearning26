package com.vokennore.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.vokennore.dto.UserProfileDto;
import com.vokennore.service.UserProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class UserProfileController extends BaseController {

    private final UserProfileService userProfileService;

    @Autowired
    public UserProfileController(UserProfileService userProfileService, ObjectMapper objectMapper) {
        super(objectMapper);
        this.userProfileService = userProfileService;
    }

    public String create(UserProfileDto dto) {
        return toJson(userProfileService.create(dto));
    }

    public String getById(Long userId) {
        return toJson(userProfileService.getById(userId));
    }

    public String getAll() {
        return toJson(userProfileService.getAll());
    }

    public String update(Long userId, UserProfileDto dto) {
        return toJson(userProfileService.update(userId, dto));
    }

    public void delete(Long userId) {
        userProfileService.delete(userId);
    }
}
