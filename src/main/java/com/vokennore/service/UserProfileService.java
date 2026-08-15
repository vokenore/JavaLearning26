package com.vokennore.service;

import com.vokennore.dto.UserProfileDto;

import java.util.List;

public interface UserProfileService {

    UserProfileDto create(UserProfileDto dto);

    UserProfileDto getById(Long id);

    List<UserProfileDto> getAll();

    UserProfileDto update(Long id, UserProfileDto dto);

    void delete(Long id);
}
