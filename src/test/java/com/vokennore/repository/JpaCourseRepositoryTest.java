package com.vokennore.repository;

import com.vokennore.config.TestJpaConfig;
import com.vokennore.entity.Course;
import com.vokennore.entity.Difficulty;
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
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = TestJpaConfig.class)
@Transactional
@Commit
@SqlGroup({
        @Sql(scripts = "classpath:sql/course-setup.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD),
        @Sql(scripts = "classpath:sql/course-cleanup.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
})
class JpaCourseRepositoryTest {

    @Autowired
    private CourseRepository courseRepository;

    @PersistenceContext
    private EntityManager entityManager;

    @Test
    void savesAndFindsCourseById() {
        Course course = new Course(null, "Java Basics", Difficulty.EASY, "Intro course");
        Course saved = courseRepository.save(course);
        entityManager.flush();

        Optional<Course> found = courseRepository.findById(saved.getId());

        assertTrue(found.isPresent());
        assertEquals("Java Basics", found.get().getName());
    }

    @Test
    void updatesCourse() {
        Course course = courseRepository.findById(1001L).orElseThrow();

        course.setName("Updated Course Name");
        courseRepository.update(course);
        entityManager.flush();

        Course reloaded = courseRepository.findById(1001L).orElseThrow();
        assertEquals("Updated Course Name", reloaded.getName());
    }

    @Test
    void deletesCourseById() {
        courseRepository.deleteById(1002L);
        entityManager.flush();

        assertTrue(courseRepository.findById(1002L).isEmpty());
    }

    @Test
    void findsCoursesByDifficultyUsingCriteriaApi() {
        List<Course> easyCourses = courseRepository.findByDifficulty(Difficulty.EASY);

        assertFalse(easyCourses.isEmpty());
        assertTrue(easyCourses.stream().allMatch(c -> c.getDifficulty() == Difficulty.EASY));
    }

    @Test
    void fetchesCourseWithLessonsUsingCriteriaApiFetch() {
        Course fetched = courseRepository.findByIdWithLessons(1005L).orElseThrow();

        assertEquals(2, fetched.getLessons().size());
    }
}
