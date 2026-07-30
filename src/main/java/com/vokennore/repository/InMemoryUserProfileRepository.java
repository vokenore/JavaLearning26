package com.vokennore.repository;

import com.vokennore.entity.UserProfile;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryUserProfileRepository implements UserProfileRepository {

    private final Map<Long, UserProfile> storage = new HashMap<>();

    @Override
    public UserProfile save(UserProfile profile) {
        storage.put(profile.getUserId(), profile);
        return profile;
    }

    @Override
    public Optional<UserProfile> findById(Long userId) {
        return Optional.ofNullable(storage.get(userId));
    }

    @Override
    public List<UserProfile> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void deleteById(Long userId) {
        storage.remove(userId);
    }
}
