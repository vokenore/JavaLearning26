package com.vokennore.service;

import com.vokennore.dto.UserProfileDto;
import com.vokennore.entity.User;
import com.vokennore.entity.UserProfile;
import com.vokennore.exception.NotFoundException;
import com.vokennore.repository.UserProfileRepository;
import com.vokennore.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class UserProfileServiceImpl implements UserProfileService {

    private final UserProfileRepository userProfileRepository;
    private final UserRepository userRepository;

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
    public UserProfileDto getById(Long id) {
        return userProfileRepository.findById(id)
                .map(UserProfileDto::fromEntity)
                .orElseThrow(() -> new NotFoundException(id));
    }

    @Override
    public List<UserProfileDto> getAll() {
        return userProfileRepository.findAll().stream()
                .map(UserProfileDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public UserProfileDto update(Long id, UserProfileDto dto) {
        UserProfile existing = userProfileRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(id));
        existing.setUser(userRepository.getReference(dto.getUserId()));
        existing.setAvatarUrl(dto.getAvatarUrl());
        existing.setPhoneNumber(dto.getPhoneNumber());
        existing.setFirstName(dto.getFirstName());
        existing.setLastName(dto.getLastName());
        UserProfile updated = userProfileRepository.update(existing);
        return UserProfileDto.fromEntity(updated);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        userProfileRepository.deleteById(id);
    }
}
