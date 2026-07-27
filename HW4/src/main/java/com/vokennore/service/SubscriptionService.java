package com.vokennore.service;

import com.vokennore.dto.SubscriptionDto;
import com.vokennore.entity.Subscription;
import com.vokennore.repository.SubscriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;

    @Autowired
    public SubscriptionService(SubscriptionRepository subscriptionRepository) {
        this.subscriptionRepository = subscriptionRepository;
    }

    public SubscriptionDto create(SubscriptionDto dto) {
        Subscription saved = subscriptionRepository.save(toEntity(dto));
        return toDto(saved);
    }

    public SubscriptionDto getById(Integer userId, Integer courseId) {
        return subscriptionRepository.findById(userId, courseId)
                .map(this::toDto)
                .orElseThrow(() -> new RuntimeException("Subscription not found: " + userId + "/" + courseId));
    }

    public List<SubscriptionDto> getAll() {
        return subscriptionRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public SubscriptionDto update(Integer userId, Integer courseId, SubscriptionDto dto) {
        subscriptionRepository.findById(userId, courseId)
                .orElseThrow(() -> new RuntimeException("Subscription not found: " + userId + "/" + courseId));
        dto.setUserId(userId);
        dto.setCourseId(courseId);
        Subscription updated = subscriptionRepository.save(toEntity(dto));
        return toDto(updated);
    }

    public void delete(Integer userId, Integer courseId) {
        subscriptionRepository.deleteById(userId, courseId);
    }

    private Subscription toEntity(SubscriptionDto dto) {
        return new Subscription(dto.getUserId(), dto.getCourseId(), dto.getCurrentLesson(),
                dto.getStartDate(), dto.getIsFinished(), dto.getMentorId());
    }

    private SubscriptionDto toDto(Subscription entity) {
        return new SubscriptionDto(entity.getUserId(), entity.getCourseId(), entity.getCurrentLesson(),
                entity.getStartDate(), entity.getIsFinished(), entity.getMentorId());
    }
}