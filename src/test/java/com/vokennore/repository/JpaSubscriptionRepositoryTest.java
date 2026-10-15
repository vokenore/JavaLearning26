package com.vokennore.repository;

import com.vokennore.config.TestJpaConfig;
import com.vokennore.entity.Course;
import com.vokennore.entity.Subscription;
import com.vokennore.entity.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.annotation.Commit;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.jdbc.SqlGroup;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = TestJpaConfig.class)
@Transactional
@Commit
@SqlGroup({
        @Sql(scripts = "classpath:sql/subscription-setup.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD),
        @Sql(scripts = "classpath:sql/subscription-cleanup.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
})
class JpaSubscriptionRepositoryTest {

    @Autowired
    private SubscriptionRepository subscriptionRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CourseRepository courseRepository;

    @PersistenceContext
    private EntityManager entityManager;

    @Test
    void savesAndFindsSubscriptionByUserAndCourse() {
        User student = userRepository.getReference(7001L);
        Course course = courseRepository.getReference(7002L);
        subscriptionRepository.save(new Subscription(student, course, null, LocalDate.of(2026, 1, 1), false, null));
        entityManager.flush();

        Subscription found = subscriptionRepository.findById(7001L, 7002L).orElseThrow();

        assertThat(found.getStartDate()).isEqualTo(LocalDate.of(2026, 1, 1));
        assertThat(found.getIsFinished()).isFalse();
    }

    @Test
    void updatesSubscription() {
        Subscription subscription = subscriptionRepository.findById(7001L, 7001L).orElseThrow();

        subscription.setIsFinished(true);
        subscriptionRepository.update(subscription);
        entityManager.flush();

        Subscription reloaded = subscriptionRepository.findById(7001L, 7001L).orElseThrow();

        assertThat(reloaded.getIsFinished()).isTrue();
        assertThat(reloaded.getMentor().getId()).isEqualTo(7002L);
    }

    @Test
    void deletesSubscriptionByUserAndCourse() {
        subscriptionRepository.deleteById(7001L, 7001L);
        entityManager.flush();

        assertTrue(subscriptionRepository.findById(7001L, 7001L).isEmpty());
    }

    @Test
    void findsSubscriptionsByStudentOrMentorId() {
        assertThat(subscriptionRepository.findByStudentOrMentorId(7001L)).hasSize(1);
        assertThat(subscriptionRepository.findByStudentOrMentorId(7002L)).hasSize(1);
        assertThat(subscriptionRepository.findByStudentOrMentorId(7003L)).isEmpty();
    }
}
