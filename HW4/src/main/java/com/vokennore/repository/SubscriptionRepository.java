package com.vokennore.repository;

import com.vokennore.entity.Subscription;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class SubscriptionRepository {

    private final Map<SubscriptionId, Subscription> storage = new HashMap<>();

    public Subscription save(Subscription subscription) {
        SubscriptionId id = new SubscriptionId(subscription.getUserId(), subscription.getCourseId());
        storage.put(id, subscription);
        return subscription;
    }

    public Optional<Subscription> findById(Integer userId, Integer courseId) {
        return Optional.ofNullable(storage.get(new SubscriptionId(userId, courseId)));
    }

    public List<Subscription> findAll() {
        return new ArrayList<>(storage.values());
    }

    public void deleteById(Integer userId, Integer courseId) {
        storage.remove(new SubscriptionId(userId, courseId));
    }
}