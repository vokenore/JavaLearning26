package com.vokennore.service;

import com.vokennore.dto.UserProfileDto;
import com.vokennore.entity.UserProfile;
import com.vokennore.repository.UserProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserProfileService {

    private final UserProfileRepository userProfileRepository;

    @Autowired
    public UserProfileService(UserProfileRepository userProfileRepository) {
        this.userProfileRepository = userProfileRepository;
    }

    public UserProfileDto create(UserProfileDto dto) {
        UserProfile saved = userProfileRepository.save(toEntity(dto));
        return toDto(saved);
    }

    public UserProfileDto getById(Integer userId) {
        return userProfileRepository.findById(userId)
                .map(this::toDto)
                .orElseThrow(() -> new RuntimeException("UserProfile not found: " + userId));
    }

    public List<UserProfileDto> getAll() {
        return userProfileRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public UserProfileDto update(Integer userId, UserProfileDto dto) {
        userProfileRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("UserProfile not found: " + userId));
        dto.setUserId(userId);
        UserProfile updated = userProfileRepository.save(toEntity(dto));
        return toDto(updated);
    }

    public void delete(Integer userId) {
        userProfileRepository.deleteById(userId);
    }

    private UserProfile toEntity(UserProfileDto dto) {
        return new UserProfile(dto.getUserId(), dto.getAvatarUrl(), dto.getPhoneNumber(),
                dto.getEmail(), dto.getFirstName(), dto.getLastName());
    }

    private UserProfileDto toDto(UserProfile entity) {
        return new UserProfileDto(entity.getUserId(), entity.getAvatarUrl(), entity.getPhoneNumber(),
                entity.getEmail(), entity.getFirstName(), entity.getLastName());
    }
}