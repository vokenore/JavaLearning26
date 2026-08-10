package com.vokennore.service;

import com.vokennore.dto.UserProfileDto;
import com.vokennore.entity.User;
import com.vokennore.entity.UserProfile;
import com.vokennore.repository.UserProfileRepository;
import com.vokennore.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserProfileServiceImpl implements UserProfileService {

    private final UserProfileRepository userProfileRepository;
    private final UserRepository userRepository;

    @Autowired
    public UserProfileServiceImpl(UserProfileRepository userProfileRepository, UserRepository userRepository) {
        this.userProfileRepository = userProfileRepository;
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public UserProfileDto create(UserProfileDto dto) {
        User user = userRepository.getReference(dto.getUserId());
        UserProfile entity = new UserProfile(user, dto.getAvatarUrl(), dto.getPhoneNumber(),
                dto.getFirstName(), dto.getLastName());
        UserProfile saved = userProfileRepository.save(entity);
        return UserProfileDto.fromEntity(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public UserProfileDto getById(Long userId) {
        return userProfileRepository.findById(userId)
                .map(UserProfileDto::fromEntity)
                .orElseThrow(() -> new RuntimeException("UserProfile not found: " + userId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserProfileDto> getAll() {
        return userProfileRepository.findAll().stream()
                .map(UserProfileDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public UserProfileDto update(Long userId, UserProfileDto dto) {
        UserProfile existing = userProfileRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("UserProfile not found: " + userId));
        existing.setAvatarUrl(dto.getAvatarUrl());
        existing.setPhoneNumber(dto.getPhoneNumber());
        existing.setFirstName(dto.getFirstName());
        existing.setLastName(dto.getLastName());
        UserProfile updated = userProfileRepository.update(existing);
        return UserProfileDto.fromEntity(updated);
    }

    @Override
    @Transactional
    public void delete(Long userId) {
        userProfileRepository.deleteById(userId);
    }
}
