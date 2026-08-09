package com.vokennore.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.vokennore.dto.SubscriptionDto;
import com.vokennore.service.SubscriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class SubscriptionController extends BaseController {

    private final SubscriptionService subscriptionService;

    @Autowired
    public SubscriptionController(SubscriptionService subscriptionService, ObjectMapper objectMapper) {
        super(objectMapper);
        this.subscriptionService = subscriptionService;
    }

    public String create(SubscriptionDto dto) {
        return toJson(subscriptionService.create(dto));
    }

    public String getById(Long userId, Long courseId) {
        return toJson(subscriptionService.getById(userId, courseId));
    }

    public String getAll() {
        return toJson(subscriptionService.getAll());
    }

    public String update(Long userId, Long courseId, SubscriptionDto dto) {
        return toJson(subscriptionService.update(userId, courseId, dto));
    }

    public void delete(Long userId, Long courseId) {
        subscriptionService.delete(userId, courseId);
    }

    public String enrollAndSetCurrentLesson(SubscriptionDto dto, Long currentLessonId) {
        return toJson(subscriptionService.enrollAndSetCurrentLesson(dto, currentLessonId));
    }
}
