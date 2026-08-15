package com.vokennore.service;

import com.vokennore.dto.UserCreateDto;
import com.vokennore.dto.UserDto;
import com.vokennore.entity.Role;

import java.util.List;

public interface UserService {

    UserDto create(UserCreateDto dto);

    UserDto getById(Long userId);

    List<UserDto> getAll();

    UserDto update(Long userId, UserDto dto);

    void delete(Long userId);

    List<UserDto> getByRole(Role role);

    int countSubscriptionsAsStudent(Long userId);
}
