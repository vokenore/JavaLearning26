package com.vokennore.repository;

import com.vokennore.config.TestJpaConfig;
import com.vokennore.entity.Course;
import com.vokennore.entity.Difficulty;
import com.vokennore.entity.Lesson;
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

        Course found = courseRepository.findById(saved.getId()).orElseThrow();

        Course expected = new Course(null, "Java Basics", Difficulty.EASY, "Intro course");
        assertThat(found)
                .usingRecursiveComparison()
                .comparingOnlyFields("name", "difficulty", "description")
                .isEqualTo(expected);
    }

    @Test
    void updatesCourse() {
        Course course = courseRepository.findById(1001L).orElseThrow();

        course.setName("Updated Course Name");
        course.setDifficulty(Difficulty.HARD);
        course.setDescription("Updated description");
        courseRepository.update(course);
        entityManager.flush();

        Course reloaded = courseRepository.findById(1001L).orElseThrow();

        Course expected = new Course(null, "Updated Course Name", Difficulty.HARD, "Updated description");
        assertThat(reloaded)
                .usingRecursiveComparison()
                .comparingOnlyFields("name", "difficulty", "description")
                .isEqualTo(expected);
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

        assertTrue(easyCourses.stream().allMatch(c -> c.getDifficulty() == Difficulty.EASY));

        Course found = easyCourses.stream()
                .filter(c -> c.getId().equals(1003L))
                .findFirst()
                .orElseThrow();
        Course expected = new Course(null, "Easy Fixture Course", Difficulty.EASY, "d1");
        assertThat(found)
                .usingRecursiveComparison()
                .comparingOnlyFields("name", "difficulty", "description")
                .isEqualTo(expected);
    }

    @Test
    void fetchesCourseWithLessonsUsingCriteriaApiFetch() {
        Course fetched = courseRepository.findByIdWithLessons(1005L).orElseThrow();

        assertThat(fetched.getLessons()).hasSize(2);

        Lesson firstLesson = fetched.getLessons().stream()
                .filter(l -> l.getId().equals(1001L))
                .findFirst()
                .orElseThrow();
        Lesson expectedFirst = new Lesson(null, "Fixture Lesson 1", 1, "content 1");
        assertThat(firstLesson)
                .usingRecursiveComparison()
                .comparingOnlyFields("name", "chapter", "content")
                .isEqualTo(expectedFirst);

        Lesson secondLesson = fetched.getLessons().stream()
                .filter(l -> l.getId().equals(1002L))
                .findFirst()
                .orElseThrow();
        Lesson expectedSecond = new Lesson(null, "Fixture Lesson 2", 2, "content 2");
        assertThat(secondLesson)
                .usingRecursiveComparison()
                .comparingOnlyFields("name", "chapter", "content")
                .isEqualTo(expectedSecond);
    }
}
