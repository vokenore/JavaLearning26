package com.vokennore.service;

import com.vokennore.dto.UserProfileDto;

import java.util.List;

public interface UserProfileService {

    UserProfileDto create(UserProfileDto dto);

    UserProfileDto getById(Long userId);

    List<UserProfileDto> getAll();

    UserProfileDto update(Long userId, UserProfileDto dto);

    void delete(Long userId);
}
