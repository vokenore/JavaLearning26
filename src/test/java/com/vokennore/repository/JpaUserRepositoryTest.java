package com.vokennore.repository;

import com.vokennore.config.TestJpaConfig;
import com.vokennore.entity.Course;
import com.vokennore.entity.Difficulty;
import com.vokennore.entity.Role;
import com.vokennore.entity.Subscription;
import com.vokennore.entity.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = TestJpaConfig.class)
@Transactional
class JpaUserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private SubscriptionRepository subscriptionRepository;

    @PersistenceContext
    private EntityManager entityManager;

    @Test
    void savesAndFindsUserById() {
        User user = userRepository.save(new User(null, "test@example.com", "pass", Role.STUDENT));

        Optional<User> found = userRepository.findById(user.getUserId());

        assertTrue(found.isPresent());
        assertEquals("test@example.com", found.get().getEmail());
    }

    @Test
    void deletesUserById() {
        User user = userRepository.save(new User(null, "delete-me@example.com", "pass", Role.STUDENT));
        Long id = user.getUserId();

        userRepository.deleteById(id);

        assertTrue(userRepository.findById(id).isEmpty());
    }

    @Test
    void findsUsersByRoleUsingCriteriaApi() {
        userRepository.save(new User(null, "student1@example.com", "pass", Role.STUDENT));
        userRepository.save(new User(null, "mentor1@example.com", "pass", Role.MENTOR));

        List<User> students = userRepository.findByRole(Role.STUDENT);

        assertTrue(students.stream().allMatch(u -> u.getRole() == Role.STUDENT));
    }

    @Test
    void fetchesUserWithSubscriptionsUsingEntityGraph() {
        User student = userRepository.save(new User(null, "graph-student@example.com", "pass", Role.STUDENT));
        Course course = courseRepository.save(new Course(null, "Graph course", Difficulty.EASY, "desc"));
        subscriptionRepository.save(new Subscription(student, course, null, LocalDate.now(), false, null));

        entityManager.flush();
        entityManager.clear();

        User fetched = userRepository.findByIdWithSubscriptions(student.getUserId()).orElseThrow();

        assertEquals(1, fetched.getSubscriptionsAsStudent().size());
    }
}
