package com.vokennore.controller;

import com.vokennore.dto.UserProfileDto;
import com.vokennore.service.UserProfileService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/user-profiles")
public class UserProfileController {

    private final UserProfileService userProfileService;

    public UserProfileController(UserProfileService userProfileService) {
        this.userProfileService = userProfileService;
    }

    @PostMapping
    public UserProfileDto create(@RequestBody UserProfileDto dto) {
        return userProfileService.create(dto);
    }

    @GetMapping("/{id}")
    public UserProfileDto getById(@PathVariable("id") Long id) {
        return userProfileService.getById(id);
    }

    @GetMapping
    public List<UserProfileDto> getAll() {
        return userProfileService.getAll();
    }

    @PutMapping("/{id}")
    public UserProfileDto update(@PathVariable("id") Long id, @RequestBody UserProfileDto dto) {
        return userProfileService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") Long id) {
        userProfileService.delete(id);
    }
}
