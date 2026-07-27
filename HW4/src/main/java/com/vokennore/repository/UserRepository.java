package com.vokennore.repository;

import com.vokennore.entity.User;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class UserRepository {

    private final Map<Integer, User> storage = new HashMap<>();
    private final AtomicInteger idGenerator = new AtomicInteger(0);

    public User save(User user) {
        if (user.getUserId() == null) {
            user.setUserId(idGenerator.incrementAndGet());
        }
        storage.put(user.getUserId(), user);
        return user;
    }

    public Optional<User> findById(Integer userId) {
        return Optional.ofNullable(storage.get(userId));
    }

    public List<User> findAll() {
        return new ArrayList<>(storage.values());
    }

    public void deleteById(Integer userId) {
        storage.remove(userId);
    }
}