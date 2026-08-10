package com.vokennore.service;

import com.vokennore.dto.SubscriptionDto;
import com.vokennore.entity.Course;
import com.vokennore.entity.Lesson;
import com.vokennore.entity.Subscription;
import com.vokennore.entity.User;
import com.vokennore.repository.CourseRepository;
import com.vokennore.repository.LessonRepository;
import com.vokennore.repository.SubscriptionRepository;
import com.vokennore.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SubscriptionServiceImpl implements SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;
    private final LessonRepository lessonRepository;

    @Autowired
    public SubscriptionServiceImpl(SubscriptionRepository subscriptionRepository, UserRepository userRepository,
                                    CourseRepository courseRepository, LessonRepository lessonRepository) {
        this.subscriptionRepository = subscriptionRepository;
        this.userRepository = userRepository;
        this.courseRepository = courseRepository;
        this.lessonRepository = lessonRepository;
    }

    @Override
    @Transactional
    public SubscriptionDto create(SubscriptionDto dto) {
        Subscription entity = buildEntity(dto);
        Subscription saved = subscriptionRepository.save(entity);
        return SubscriptionDto.fromEntity(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public SubscriptionDto getById(Long userId, Long courseId) {
        return subscriptionRepository.findById(userId, courseId)
                .map(SubscriptionDto::fromEntity)
                .orElseThrow(() -> new RuntimeException("Subscription not found: " + userId + "/" + courseId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<SubscriptionDto> getAll() {
        return subscriptionRepository.findAll().stream()
                .map(SubscriptionDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public SubscriptionDto update(Long userId, Long courseId, SubscriptionDto dto) {
        Subscription existing = subscriptionRepository.findById(userId, courseId)
                .orElseThrow(() -> new RuntimeException("Subscription not found: " + userId + "/" + courseId));
        existing.setCurrentLesson(dto.getCurrentLesson() != null ? lessonRepository.getReference(dto.getCurrentLesson()) : null);
        existing.setStartDate(dto.getStartDate());
        existing.setIsFinished(dto.getIsFinished());
        existing.setMentor(dto.getMentorId() != null ? userRepository.getReference(dto.getMentorId()) : null);
        Subscription updated = subscriptionRepository.update(existing);
        return SubscriptionDto.fromEntity(updated);
    }

    @Override
    @Transactional
    public void delete(Long userId, Long courseId) {
        subscriptionRepository.deleteById(userId, courseId);
    }

    @Override
    @Transactional
    public SubscriptionDto enrollAndSetCurrentLesson(SubscriptionDto dto, Long currentLessonId) {
        if (currentLessonId != null && currentLessonId <= 0) {
            throw new IllegalArgumentException("Invalid lesson id: " + currentLessonId);
        }

        Subscription subscription = subscriptionRepository.findById(dto.getUserId(), dto.getCourseId())
                .orElseGet(() -> subscriptionRepository.save(buildEntity(dto)));

        subscription.setCurrentLesson(currentLessonId != null ? lessonRepository.getReference(currentLessonId) : null);
        Subscription updated = subscriptionRepository.update(subscription);
        return SubscriptionDto.fromEntity(updated);
    }

    private Subscription buildEntity(SubscriptionDto dto) {
        User student = userRepository.getReference(dto.getUserId());
        Course course = courseRepository.getReference(dto.getCourseId());
        Lesson currentLesson = dto.getCurrentLesson() != null ? lessonRepository.getReference(dto.getCurrentLesson()) : null;
        User mentor = dto.getMentorId() != null ? userRepository.getReference(dto.getMentorId()) : null;
        return new Subscription(student, course, currentLesson, dto.getStartDate(), dto.getIsFinished(), mentor);
    }
}
