package com.vokennore.repository;

import com.vokennore.entity.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryUserRepository implements UserRepository {

    private final Map<Long, User> storage = new HashMap<>();
    private long idCounter = 0;

    @Override
    public User save(User user) {
        if (user.getUserId() == null) {
            idCounter++;
            user.setUserId(idCounter);
        }
        storage.put(user.getUserId(), user);
        return user;
    }

    @Override
    public Optional<User> findById(Long userId) {
        return Optional.ofNullable(storage.get(userId));
    }

    @Override
    public List<User> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void deleteById(Long userId) {
        storage.remove(userId);
    }
}
