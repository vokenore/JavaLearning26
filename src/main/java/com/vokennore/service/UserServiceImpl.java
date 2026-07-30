package com.vokennore.service;

import com.vokennore.dto.UserCreateDto;
import com.vokennore.dto.UserDto;
import com.vokennore.entity.User;
import com.vokennore.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Autowired
    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDto create(UserCreateDto dto) {
        User saved = userRepository.save(dto.toEntity());
        return UserDto.fromEntity(saved);
    }

    @Override
    public UserDto getById(Long userId) {
        return userRepository.findById(userId)
                .map(UserDto::fromEntity)
                .orElseThrow(() -> new RuntimeException("User not found: " + userId));
    }

    @Override
    public List<UserDto> getAll() {
        return userRepository.findAll().stream()
                .map(UserDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public UserDto update(Long userId, UserDto dto) {
        User existing = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found: " + userId));
        existing.setEmail(dto.getEmail());
        existing.setRole(dto.getRole());
        User updated = userRepository.save(existing);
        return UserDto.fromEntity(updated);
    }

    @Override
    public void delete(Long userId) {
        userRepository.deleteById(userId);
    }
}
