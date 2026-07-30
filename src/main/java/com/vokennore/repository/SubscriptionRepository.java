package com.vokennore.repository;

import com.vokennore.entity.Subscription;

import java.util.List;
import java.util.Optional;

public interface SubscriptionRepository {

    Subscription save(Subscription subscription);

    Optional<Subscription> findById(Long userId, Long courseId);

    List<Subscription> findAll();

    void deleteById(Long userId, Long courseId);
}
