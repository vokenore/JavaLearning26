package com.vokennore.controller;

import com.vokennore.dto.SubscriptionDto;
import com.vokennore.dto.SubscriptionProgressDto;
import com.vokennore.service.SubscriptionService;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/subscriptions")
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    public SubscriptionController(SubscriptionService subscriptionService) {
        this.subscriptionService = subscriptionService;
    }

    @PostMapping
    public SubscriptionDto create(@RequestBody SubscriptionDto dto) {
        return subscriptionService.create(dto);
    }

    @GetMapping("/{userId}/{courseId}")
    public SubscriptionDto getById(@PathVariable("userId") Long userId, @PathVariable("courseId") Long courseId,
                                    Authentication auth) {
        return subscriptionService.getById(userId, courseId, auth);
    }

    @GetMapping("/my")
    public List<SubscriptionDto> getMy(Authentication auth) {
        return subscriptionService.getMy(auth);
    }

    @PatchMapping("/{userId}/{courseId}/progress")
    public SubscriptionDto updateProgress(@PathVariable("userId") Long userId, @PathVariable("courseId") Long courseId,
                                           @RequestBody SubscriptionProgressDto dto, Authentication auth) {
        return subscriptionService.updateProgress(userId, courseId, dto, auth);
    }

    @GetMapping
    public List<SubscriptionDto> getAll() {
        return subscriptionService.getAll();
    }

    @PutMapping("/{userId}/{courseId}")
    public SubscriptionDto update(@PathVariable("userId") Long userId, @PathVariable("courseId") Long courseId,
                                   @RequestBody SubscriptionDto dto) {
        return subscriptionService.update(userId, courseId, dto);
    }

    @DeleteMapping("/{userId}/{courseId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("userId") Long userId, @PathVariable("courseId") Long courseId) {
        subscriptionService.delete(userId, courseId);
    }

    @PostMapping("/enroll")
    public SubscriptionDto enrollAndSetCurrentLesson(@RequestBody SubscriptionDto dto,
                                                       @RequestParam(value = "currentLessonId", required = false) Long currentLessonId) {
        return subscriptionService.enrollAndSetCurrentLesson(dto, currentLessonId);
    }
}
