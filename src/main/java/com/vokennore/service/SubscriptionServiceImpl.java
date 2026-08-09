package com.vokennore.service;

import com.vokennore.aop.Transaction;
import com.vokennore.dto.SubscriptionDto;
import com.vokennore.entity.Subscription;
import com.vokennore.repository.SubscriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SubscriptionServiceImpl implements SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;

    @Autowired
    public SubscriptionServiceImpl(SubscriptionRepository subscriptionRepository) {
        this.subscriptionRepository = subscriptionRepository;
    }

    @Override
    public SubscriptionDto create(SubscriptionDto dto) {
        Subscription saved = subscriptionRepository.save(dto.toEntity());
        return SubscriptionDto.fromEntity(saved);
    }

    @Override
    public SubscriptionDto getById(Long userId, Long courseId) {
        return subscriptionRepository.findById(userId, courseId)
                .map(SubscriptionDto::fromEntity)
                .orElseThrow(() -> new RuntimeException("Subscription not found: " + userId + "/" + courseId));
    }

    @Override
    public List<SubscriptionDto> getAll() {
        return subscriptionRepository.findAll().stream()
                .map(SubscriptionDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public SubscriptionDto update(Long userId, Long courseId, SubscriptionDto dto) {
        subscriptionRepository.findById(userId, courseId)
                .orElseThrow(() -> new RuntimeException("Subscription not found: " + userId + "/" + courseId));
        dto.setUserId(userId);
        dto.setCourseId(courseId);
        Subscription updated = subscriptionRepository.save(dto.toEntity());
        return SubscriptionDto.fromEntity(updated);
    }

    @Override
    public void delete(Long userId, Long courseId) {
        subscriptionRepository.deleteById(userId, courseId);
    }

    @Transaction
    @Override
    public SubscriptionDto enrollAndSetCurrentLesson(SubscriptionDto dto, Long currentLessonId) {
        Subscription saved = subscriptionRepository.save(dto.toEntity());

        if (currentLessonId != null && currentLessonId <= 0) {
            throw new IllegalArgumentException("Invalid lesson id: " + currentLessonId);
        }

        saved.setCurrentLesson(currentLessonId);
        Subscription updated = subscriptionRepository.save(saved);
        return SubscriptionDto.fromEntity(updated);
    }
}
