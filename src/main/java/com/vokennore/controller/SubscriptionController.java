package com.vokennore.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.vokennore.dto.SubscriptionDto;
import com.vokennore.service.SubscriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import java.util.Map;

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

    public String getById(Integer userId, Integer courseId) {
        return toJson(subscriptionService.getById(userId, courseId));
    }

    public String getAll() {
        return toJson(subscriptionService.getAll());
    }

    public String update(Integer userId, Integer courseId, SubscriptionDto dto) {
        return toJson(subscriptionService.update(userId, courseId, dto));
    }

    public String delete(Integer userId, Integer courseId) {
        subscriptionService.delete(userId, courseId);
        return toJson(Map.of("status", "deleted", "userId", userId, "courseId", courseId));
    }
}