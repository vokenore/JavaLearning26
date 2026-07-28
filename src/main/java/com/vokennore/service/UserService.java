package com.vokennore.service;

import com.vokennore.dto.UserDto;
import com.vokennore.entity.User;
import com.vokennore.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserDto create(UserDto dto) {
        User entity = toEntity(dto);
        User saved = userRepository.save(entity);
        return toDto(saved);
    }

    public UserDto getById(Integer userId) {
        return userRepository.findById(userId)
                .map(this::toDto)
                .orElseThrow(() -> new RuntimeException("User not found: " + userId));
    }

    public List<UserDto> getAll() {
        return userRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public UserDto update(Integer userId, UserDto dto) {
        userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found: " + userId));
        dto.setUserId(userId);
        User updated = userRepository.save(toEntity(dto));
        return toDto(updated);
    }

    public void delete(Integer userId) {
        userRepository.deleteById(userId);
    }

    private User toEntity(UserDto dto) {
        return new User(dto.getUserId(), dto.getEmail(), dto.getPassword(), dto.getRole());
    }

    private UserDto toDto(User entity) {
        return new UserDto(entity.getUserId(), entity.getEmail(), entity.getPassword(), entity.getRole());
    }
}