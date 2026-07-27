package com.vokennore.repository;

import com.vokennore.entity.UserProfile;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class UserProfileRepository {

    private final Map<Integer, UserProfile> storage = new HashMap<>();

    public UserProfile save(UserProfile profile) {
        storage.put(profile.getUserId(), profile);
        return profile;
    }

    public Optional<UserProfile> findById(Integer userId) {
        return Optional.ofNullable(storage.get(userId));
    }

    public List<UserProfile> findAll() {
        return new ArrayList<>(storage.values());
    }

    public void deleteById(Integer userId) {
        storage.remove(userId);
    }
}