package com.vokennore.service;

import com.vokennore.dto.UserProfileDto;
import com.vokennore.entity.UserProfile;
import com.vokennore.repository.UserProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserProfileServiceImpl implements UserProfileService {

    private final UserProfileRepository userProfileRepository;

    @Autowired
    public UserProfileServiceImpl(UserProfileRepository userProfileRepository) {
        this.userProfileRepository = userProfileRepository;
    }

    @Override
    public UserProfileDto create(UserProfileDto dto) {
        UserProfile saved = userProfileRepository.save(dto.toEntity());
        return UserProfileDto.fromEntity(saved);
    }

    @Override
    public UserProfileDto getById(Long userId) {
        return userProfileRepository.findById(userId)
                .map(UserProfileDto::fromEntity)
                .orElseThrow(() -> new RuntimeException("UserProfile not found: " + userId));
    }

    @Override
    public List<UserProfileDto> getAll() {
        return userProfileRepository.findAll().stream()
                .map(UserProfileDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public UserProfileDto update(Long userId, UserProfileDto dto) {
        userProfileRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("UserProfile not found: " + userId));
        dto.setUserId(userId);
        UserProfile updated = userProfileRepository.save(dto.toEntity());
        return UserProfileDto.fromEntity(updated);
    }

    @Override
    public void delete(Long userId) {
        userProfileRepository.deleteById(userId);
    }
}
