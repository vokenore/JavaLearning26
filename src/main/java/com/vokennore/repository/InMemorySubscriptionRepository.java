package com.vokennore.repository;

import com.vokennore.entity.Subscription;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemorySubscriptionRepository implements SubscriptionRepository {

    private final Map<SubscriptionId, Subscription> storage = new HashMap<>();

    @Override
    public Subscription save(Subscription subscription) {
        SubscriptionId id = new SubscriptionId(subscription.getUserId(), subscription.getCourseId());
        storage.put(id, subscription);
        return subscription;
    }

    @Override
    public Optional<Subscription> findById(Long userId, Long courseId) {
        return Optional.ofNullable(storage.get(new SubscriptionId(userId, courseId)));
    }

    @Override
    public List<Subscription> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void deleteById(Long userId, Long courseId) {
        storage.remove(new SubscriptionId(userId, courseId));
    }
}
