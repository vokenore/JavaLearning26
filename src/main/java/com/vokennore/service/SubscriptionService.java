package com.vokennore.service;

import com.vokennore.dto.SubscriptionDto;

import java.util.List;

public interface SubscriptionService {

    SubscriptionDto create(SubscriptionDto dto);

    SubscriptionDto getById(Long userId, Long courseId);

    List<SubscriptionDto> getAll();

    SubscriptionDto update(Long userId, Long courseId, SubscriptionDto dto);

    void delete(Long userId, Long courseId);

    SubscriptionDto enrollAndSetCurrentLesson(SubscriptionDto dto, Long currentLessonId);
}
