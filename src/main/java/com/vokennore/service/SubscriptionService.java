package com.vokennore.service;

import com.vokennore.dto.SubscriptionDto;
import com.vokennore.dto.SubscriptionProgressDto;
import org.springframework.security.core.Authentication;

import java.util.List;

public interface SubscriptionService {

    SubscriptionDto create(SubscriptionDto dto);

    SubscriptionDto getById(Long userId, Long courseId, Authentication auth);

    List<SubscriptionDto> getAll();

    List<SubscriptionDto> getMy(Authentication auth);

    SubscriptionDto update(Long userId, Long courseId, SubscriptionDto dto);

    SubscriptionDto updateProgress(Long userId, Long courseId, SubscriptionProgressDto dto, Authentication auth);

    void delete(Long userId, Long courseId);

    SubscriptionDto enrollAndSetCurrentLesson(SubscriptionDto dto, Long currentLessonId);
}
