package com.vokennore.service;

import com.vokennore.dto.UserCreateDto;
import com.vokennore.dto.UserDto;
import com.vokennore.entity.Role;
import com.vokennore.entity.User;
import com.vokennore.exception.NotFoundException;
import com.vokennore.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public UserDto create(UserCreateDto dto) {
        User entity = dto.toEntity();
        entity.setPassword(passwordEncoder.encode(dto.getPassword()));
        User saved = userRepository.save(entity);
        return UserDto.fromEntity(saved);
    }

    @Override
    public UserDto getById(Long userId) {
        return userRepository.findById(userId)
                .map(UserDto::fromEntity)
                .orElseThrow(() -> new NotFoundException(userId));
    }

    @Override
    public List<UserDto> getAll() {
        return userRepository.findAll().stream()
                .map(UserDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public UserDto update(Long userId, UserDto dto) {
        User existing = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException(userId));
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
    public List<UserDto> getByRole(Role role) {
        return userRepository.findByRole(role).stream()
                .map(UserDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public int countSubscriptionsAsStudent(Long userId) {
        User user = userRepository.findByIdWithSubscriptions(userId)
                .orElseThrow(() -> new NotFoundException(userId));
        return user.getSubscriptionsAsStudent().size();
    }
}
