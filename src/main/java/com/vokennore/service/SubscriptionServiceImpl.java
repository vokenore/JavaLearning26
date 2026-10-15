package com.vokennore.service;

import com.vokennore.dto.SubscriptionDto;
import com.vokennore.dto.SubscriptionProgressDto;
import com.vokennore.entity.Course;
import com.vokennore.entity.Lesson;
import com.vokennore.entity.Role;
import com.vokennore.entity.Subscription;
import com.vokennore.entity.User;
import com.vokennore.exception.NotFoundException;
import com.vokennore.repository.CourseRepository;
import com.vokennore.repository.LessonRepository;
import com.vokennore.repository.SubscriptionRepository;
import com.vokennore.repository.UserRepository;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class SubscriptionServiceImpl implements SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;
    private final LessonRepository lessonRepository;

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
    public SubscriptionDto getById(Long userId, Long courseId, Authentication auth) {
        Subscription subscription = findOrThrow(userId, courseId);
        if (!isAdmin(auth) && !isStudentOf(subscription, auth) && !isMentorOf(subscription, auth)) {
            throw new AccessDeniedException("Not your subscription");
        }
        return SubscriptionDto.fromEntity(subscription);
    }

    @Override
    public List<SubscriptionDto> getAll() {
        return subscriptionRepository.findAll().stream()
                .map(SubscriptionDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public List<SubscriptionDto> getMy(Authentication auth) {
        User user = userRepository.findByEmail(auth.getName())
                .orElseThrow(() -> new NotFoundException(auth.getName()));
        return subscriptionRepository.findByStudentOrMentorId(user.getId()).stream()
                .map(SubscriptionDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public SubscriptionDto updateProgress(Long userId, Long courseId, SubscriptionProgressDto dto, Authentication auth) {
        Subscription subscription = findOrThrow(userId, courseId);
        if (!isAdmin(auth) && !isMentorOf(subscription, auth)) {
            throw new AccessDeniedException("Only the mentor of this subscription can update progress");
        }
        if (dto.getCurrentLesson() != null) {
            Lesson lesson = lessonRepository.findById(dto.getCurrentLesson())
                    .orElseThrow(() -> new NotFoundException(dto.getCurrentLesson()));
            if (!lesson.getCourse().getId().equals(courseId)) {
                throw new IllegalArgumentException("Lesson " + dto.getCurrentLesson() + " does not belong to course " + courseId);
            }
            subscription.setCurrentLesson(lesson);
        }
        if (dto.getIsFinished() != null) {
            subscription.setIsFinished(dto.getIsFinished());
        }
        return SubscriptionDto.fromEntity(subscriptionRepository.update(subscription));
    }

    @Override
    @Transactional
    public SubscriptionDto update(Long userId, Long courseId, SubscriptionDto dto) {
        Subscription existing = subscriptionRepository.findById(userId, courseId)
                .orElseThrow(() -> new NotFoundException(userId + "/" + courseId));
        existing.setCurrentLesson(dto.getCurrentLesson() != null ? lessonRepository.getReference(dto.getCurrentLesson()) : null);
        existing.setStartDate(dto.getStartDate());
        existing.setIsFinished(dto.getIsFinished());
        existing.setMentor(resolveMentor(dto.getMentorId()));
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
        User mentor = resolveMentor(dto.getMentorId());
        return new Subscription(student, course, currentLesson, dto.getStartDate(), dto.getIsFinished(), mentor);
    }

    private User resolveMentor(Long mentorId) {
        if (mentorId == null) {
            return null;
        }
        User mentor = userRepository.findById(mentorId)
                .orElseThrow(() -> new NotFoundException(mentorId));
        if (mentor.getRole() != Role.MENTOR) {
            throw new IllegalArgumentException("User " + mentorId + " is not a mentor");
        }
        return mentor;
    }

    private Subscription findOrThrow(Long userId, Long courseId) {
        return subscriptionRepository.findById(userId, courseId)
                .orElseThrow(() -> new NotFoundException(userId + "/" + courseId));
    }

    private boolean isAdmin(Authentication auth) {
        return auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
    }

    private boolean isStudentOf(Subscription subscription, Authentication auth) {
        return subscription.getStudent().getEmail().equals(auth.getName());
    }

    private boolean isMentorOf(Subscription subscription, Authentication auth) {
        return subscription.getMentor() != null && subscription.getMentor().getEmail().equals(auth.getName());
    }
}
