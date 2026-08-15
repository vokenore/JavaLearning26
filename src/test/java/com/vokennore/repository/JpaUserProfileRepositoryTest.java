package com.vokennore.repository;

import com.vokennore.config.TestJpaConfig;
import com.vokennore.entity.User;
import com.vokennore.entity.UserProfile;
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

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = TestJpaConfig.class)
@Transactional
@Commit
@SqlGroup({
        @Sql(scripts = "classpath:sql/userprofile-setup.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD),
        @Sql(scripts = "classpath:sql/userprofile-cleanup.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
})
class JpaUserProfileRepositoryTest {

    @Autowired
    private UserProfileRepository userProfileRepository;

    @Autowired
    private UserRepository userRepository;

    @PersistenceContext
    private EntityManager entityManager;

    @Test
    void savesAndFindsUserProfileById() {
        User user = userRepository.getReference(4001L);
        UserProfile profile = userProfileRepository.save(new UserProfile(user, "avatar.png", "222", "New", "Profile"));
        entityManager.flush();

        UserProfile found = userProfileRepository.findById(profile.getId()).orElseThrow();

        UserProfile expected = new UserProfile(null, "avatar.png", "222", "New", "Profile");
        assertThat(found)
                .usingRecursiveComparison()
                .comparingOnlyFields("avatarUrl", "phoneNumber", "firstName", "lastName")
                .isEqualTo(expected);
    }

    @Test
    void updatesUserProfile() {
        UserProfile profile = userProfileRepository.findById(4001L).orElseThrow();

        profile.setFirstName("Updated");
        profile.setLastName("Name");
        userProfileRepository.update(profile);
        entityManager.flush();

        UserProfile reloaded = userProfileRepository.findById(4001L).orElseThrow();

        UserProfile expected = new UserProfile(null, "avatar.png", "111", "Updated", "Name");
        assertThat(reloaded)
                .usingRecursiveComparison()
                .comparingOnlyFields("avatarUrl", "phoneNumber", "firstName", "lastName")
                .isEqualTo(expected);
    }

    @Test
    void deletesUserProfileById() {
        userProfileRepository.deleteById(4001L);
        entityManager.flush();

        assertTrue(userProfileRepository.findById(4001L).isEmpty());
    }
}
