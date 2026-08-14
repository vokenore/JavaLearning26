package com.vokennore.repository;

import com.vokennore.config.TestJpaConfig;
import com.vokennore.entity.Role;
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

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = TestJpaConfig.class)
@Transactional
@Commit
@SqlGroup({
        @Sql(scripts = "classpath:sql/user-setup.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD),
        @Sql(scripts = "classpath:sql/user-cleanup.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
})
class JpaUserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @PersistenceContext
    private EntityManager entityManager;

    @Test
    void savesAndFindsUserById() {
        User user = userRepository.save(new User(null, "test@example.com", "pass", Role.STUDENT));
        entityManager.flush();

        User found = userRepository.findById(user.getId()).orElseThrow();

        User expected = new User(null, "test@example.com", "pass", Role.STUDENT);
        assertThat(found)
                .usingRecursiveComparison()
                .comparingOnlyFields("email", "password", "role")
                .isEqualTo(expected);
    }

    @Test
    void deletesUserById() {
        userRepository.deleteById(3003L);
        entityManager.flush();

        assertTrue(userRepository.findById(3003L).isEmpty());
    }

    @Test
    void findsUsersByRoleUsingCriteriaApi() {
        List<User> students = userRepository.findByRole(Role.STUDENT);

        assertTrue(students.stream().allMatch(u -> u.getRole() == Role.STUDENT));

        User found = students.stream()
                .filter(u -> u.getId().equals(3001L))
                .findFirst()
                .orElseThrow();
        User expected = new User(null, "fixture-student1@example.com", "pass", Role.STUDENT);
        assertThat(found)
                .usingRecursiveComparison()
                .comparingOnlyFields("email", "password", "role")
                .isEqualTo(expected);
    }

    @Test
    void fetchesUserWithSubscriptionsUsingEntityGraph() {
        User fetched = userRepository.findByIdWithSubscriptions(3004L).orElseThrow();

        assertThat(fetched.getSubscriptionsAsStudent()).hasSize(1);

        Subscription subscription = fetched.getSubscriptionsAsStudent().get(0);
        assertThat(subscription.getCourse().getId()).isEqualTo(3001L);
        assertThat(subscription.getIsFinished()).isFalse();
    }
}
