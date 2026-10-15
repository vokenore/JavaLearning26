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
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import com.vokennore.dto.SubscriptionProgressDto;
import com.vokennore.entity.Lesson;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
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

        assertThrows(NotFoundException.class, () -> subscriptionService.getById(1L, 2L, auth("admin@example.com", "ROLE_ADMIN")));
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

    private void initService() {
        subscriptionService = new SubscriptionServiceImpl(subscriptionRepository, userRepository, courseRepository, lessonRepository);
    }

    private static Authentication auth(String email, String role) {
        return new UsernamePasswordAuthenticationToken(email, null, List.of(new SimpleGrantedAuthority(role)));
    }

    private Subscription subscriptionWithMentor(Course course) {
        User student = new User(1L, "student@example.com", "pass", Role.STUDENT);
        User mentor = new User(2L, "mentor@example.com", "pass", Role.MENTOR);
        return new Subscription(student, course, null, LocalDate.now(), false, mentor);
    }

    @Test
    void createRejectsMentorWithWrongRole() {
        initService();
        User notMentor = new User(5L, "student2@example.com", "pass", Role.STUDENT);
        when(userRepository.getReference(1L)).thenReturn(new User(1L, "student@example.com", "pass", Role.STUDENT));
        when(courseRepository.getReference(1L)).thenReturn(new Course(1L, "Java", Difficulty.EASY, "desc"));
        when(userRepository.findById(5L)).thenReturn(Optional.of(notMentor));

        assertThrows(IllegalArgumentException.class,
                () -> subscriptionService.create(new SubscriptionDto(1L, 1L, null, LocalDate.now(), false, 5L)));

        verify(subscriptionRepository, never()).save(any(Subscription.class));
    }

    @Test
    void createRejectsMissingMentor() {
        initService();
        when(userRepository.getReference(1L)).thenReturn(new User(1L, "student@example.com", "pass", Role.STUDENT));
        when(courseRepository.getReference(1L)).thenReturn(new Course(1L, "Java", Difficulty.EASY, "desc"));
        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class,
                () -> subscriptionService.create(new SubscriptionDto(1L, 1L, null, LocalDate.now(), false, 99L)));
    }

    @Test
    void getByIdAllowsStudentOwner() {
        initService();
        Subscription subscription = subscriptionWithMentor(new Course(1L, "Java", Difficulty.EASY, "desc"));
        when(subscriptionRepository.findById(1L, 1L)).thenReturn(Optional.of(subscription));

        SubscriptionDto result = subscriptionService.getById(1L, 1L, auth("student@example.com", "ROLE_STUDENT"));

        assertEquals(1L, result.getUserId());
    }

    @Test
    void getByIdForbidsForeignStudent() {
        initService();
        Subscription subscription = subscriptionWithMentor(new Course(1L, "Java", Difficulty.EASY, "desc"));
        when(subscriptionRepository.findById(1L, 1L)).thenReturn(Optional.of(subscription));

        assertThrows(AccessDeniedException.class,
                () -> subscriptionService.getById(1L, 1L, auth("other@example.com", "ROLE_STUDENT")));
    }

    @Test
    void getMyReturnsSubscriptionsOfCurrentUser() {
        initService();
        Subscription subscription = subscriptionWithMentor(new Course(1L, "Java", Difficulty.EASY, "desc"));
        when(userRepository.findByEmail("mentor@example.com"))
                .thenReturn(Optional.of(new User(2L, "mentor@example.com", "pass", Role.MENTOR)));
        when(subscriptionRepository.findByStudentOrMentorId(2L)).thenReturn(List.of(subscription));

        List<SubscriptionDto> result = subscriptionService.getMy(auth("mentor@example.com", "ROLE_MENTOR"));

        assertEquals(1, result.size());
        assertEquals(2L, result.get(0).getMentorId());
    }

    @Test
    void updateProgressByOwnMentorSetsLessonAndFinished() {
        initService();
        Course course = new Course(1L, "Java", Difficulty.EASY, "desc");
        Subscription subscription = subscriptionWithMentor(course);
        Lesson lesson = new Lesson(course, "L1", 1, "content");
        lesson.setId(10L);
        when(subscriptionRepository.findById(1L, 1L)).thenReturn(Optional.of(subscription));
        when(lessonRepository.findById(10L)).thenReturn(Optional.of(lesson));
        when(subscriptionRepository.update(subscription)).thenReturn(subscription);

        SubscriptionDto result = subscriptionService.updateProgress(1L, 1L,
                new SubscriptionProgressDto(10L, true), auth("mentor@example.com", "ROLE_MENTOR"));

        assertEquals(10L, result.getCurrentLesson());
        assertTrue(result.getIsFinished());
    }

    @Test
    void updateProgressByForeignMentorIsForbidden() {
        initService();
        Subscription subscription = subscriptionWithMentor(new Course(1L, "Java", Difficulty.EASY, "desc"));
        when(subscriptionRepository.findById(1L, 1L)).thenReturn(Optional.of(subscription));

        assertThrows(AccessDeniedException.class, () -> subscriptionService.updateProgress(1L, 1L,
                new SubscriptionProgressDto(10L, true), auth("other-mentor@example.com", "ROLE_MENTOR")));

        verify(subscriptionRepository, never()).update(any(Subscription.class));
    }

    @Test
    void updateProgressRejectsLessonFromAnotherCourse() {
        initService();
        Course course = new Course(1L, "Java", Difficulty.EASY, "desc");
        Course otherCourse = new Course(2L, "Spring", Difficulty.MEDIUM, "desc");
        Subscription subscription = subscriptionWithMentor(course);
        Lesson foreignLesson = new Lesson(otherCourse, "L1", 1, "content");
        foreignLesson.setId(20L);
        when(subscriptionRepository.findById(1L, 1L)).thenReturn(Optional.of(subscription));
        when(lessonRepository.findById(20L)).thenReturn(Optional.of(foreignLesson));

        assertThrows(IllegalArgumentException.class, () -> subscriptionService.updateProgress(1L, 1L,
                new SubscriptionProgressDto(20L, null), auth("mentor@example.com", "ROLE_MENTOR")));
    }
}
