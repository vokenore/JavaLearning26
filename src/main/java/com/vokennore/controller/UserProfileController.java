package com.vokennore.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.vokennore.dto.UserProfileDto;
import com.vokennore.service.UserProfileService;
import org.springframework.stereotype.Controller;

@Controller
public class UserProfileController extends BaseController {

    private final UserProfileService userProfileService;

    public UserProfileController(UserProfileService userProfileService, ObjectMapper objectMapper) {
        super(objectMapper);
        this.userProfileService = userProfileService;
    }

    public String create(UserProfileDto dto) {
        return toJson(userProfileService.create(dto));
    }

    public String getById(Long id) {
        return toJson(userProfileService.getById(id));
    }

    public String getAll() {
        return toJson(userProfileService.getAll());
    }

    public String update(Long id, UserProfileDto dto) {
        return toJson(userProfileService.update(id, dto));
    }

    public void delete(Long id) {
        userProfileService.delete(id);
    }
}
