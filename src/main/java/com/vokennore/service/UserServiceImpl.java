package com.vokennore.service;

import com.vokennore.dto.UserCreateDto;
import com.vokennore.dto.UserDto;
import com.vokennore.entity.Role;
import com.vokennore.entity.User;
import com.vokennore.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
    @Transactional
    public UserDto create(UserCreateDto dto) {
        User saved = userRepository.save(dto.toEntity());
        return UserDto.fromEntity(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public UserDto getById(Long userId) {
        return userRepository.findById(userId)
                .map(UserDto::fromEntity)
                .orElseThrow(() -> new RuntimeException("User not found: " + userId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserDto> getAll() {
        return userRepository.findAll().stream()
                .map(UserDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public UserDto update(Long userId, UserDto dto) {
        User existing = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found: " + userId));
        existing.setEmail(dto.getEmail());
        existing.setRole(dto.getRole());
        User updated = userRepository.update(existing);
        return UserDto.fromEntity(updated);
    }

    @Override
    @Transactional
    public void delete(Long userId) {
        userRepository.deleteById(userId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserDto> getByRole(Role role) {
        return userRepository.findByRole(role).stream()
                .map(UserDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public int countSubscriptionsAsStudent(Long userId) {
        User user = userRepository.findByIdWithSubscriptions(userId)
                .orElseThrow(() -> new RuntimeException("User not found: " + userId));
        return user.getSubscriptionsAsStudent().size();
    }
}
