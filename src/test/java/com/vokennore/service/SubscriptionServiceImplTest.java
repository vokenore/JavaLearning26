package com.vokennore.service;

import com.vokennore.dto.SubscriptionDto;
import com.vokennore.entity.Course;
import com.vokennore.entity.Difficulty;
import com.vokennore.entity.Role;
import com.vokennore.entity.Subscription;
import com.vokennore.entity.User;
import com.vokennore.exception.NotFoundException;
import com.vokennore.repository.CourseRepository;
import com.vokennore.repository.LessonRepository;
import com.vokennore.repository.SubscriptionRepository;
import com.vokennore.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SubscriptionServiceImplTest {

    @Mock
    private SubscriptionRepository subscriptionRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private LessonRepository lessonRepository;

    private SubscriptionServiceImpl subscriptionService;

    @Test
    void createBuildsEntityFromReferencesAndSaves() {
        subscriptionService = new SubscriptionServiceImpl(subscriptionRepository, userRepository, courseRepository, lessonRepository);
        User student = new User(1L, "alice@example.com", "pass", Role.STUDENT);
        Course course = new Course(1L, "Java Basics", Difficulty.EASY, "desc");
        when(userRepository.getReference(1L)).thenReturn(student);
        when(courseRepository.getReference(1L)).thenReturn(course);
        Subscription saved = new Subscription(student, course, null, LocalDate.now(), false, null);
        when(subscriptionRepository.save(any(Subscription.class))).thenReturn(saved);

        SubscriptionDto result = subscriptionService.create(new SubscriptionDto(1L, 1L, null, LocalDate.now(), false, null));

        assertEquals(1L, result.getUserId());
        assertEquals(1L, result.getCourseId());
        verify(subscriptionRepository, times(1)).save(any(Subscription.class));
    }

    @Test
    void getByIdThrowsNotFoundWhenMissing() {
        subscriptionService = new SubscriptionServiceImpl(subscriptionRepository, userRepository, courseRepository, lessonRepository);
        when(subscriptionRepository.findById(1L, 2L)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> subscriptionService.getById(1L, 2L));
        verify(subscriptionRepository, times(1)).findById(1L, 2L);
    }

    @Test
    void deleteCallsRepositoryDeleteByCompositeKey() {
        subscriptionService = new SubscriptionServiceImpl(subscriptionRepository, userRepository, courseRepository, lessonRepository);

        subscriptionService.delete(1L, 2L);

        verify(subscriptionRepository, times(1)).deleteById(1L, 2L);
    }

    @Test
    void enrollAndSetCurrentLessonRejectsInvalidLessonId() {
        subscriptionService = new SubscriptionServiceImpl(subscriptionRepository, userRepository, courseRepository, lessonRepository);

        assertThrows(IllegalArgumentException.class,
                () -> subscriptionService.enrollAndSetCurrentLesson(new SubscriptionDto(1L, 1L, null, LocalDate.now(), false, null), -1L));

        verify(subscriptionRepository, times(0)).findById(any(), any());
    }
}
