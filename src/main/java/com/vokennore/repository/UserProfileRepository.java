package com.vokennore.repository;

import com.vokennore.entity.UserProfile;

import java.util.List;
import java.util.Optional;

public interface UserProfileRepository {

    UserProfile save(UserProfile profile);

    UserProfile update(UserProfile profile);

    Optional<UserProfile> findById(Long userId);

    List<UserProfile> findAll();

    void deleteById(Long userId);
}
