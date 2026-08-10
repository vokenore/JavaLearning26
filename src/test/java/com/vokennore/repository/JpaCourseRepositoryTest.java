package com.vokennore.repository;

import com.vokennore.config.TestJpaConfig;
import com.vokennore.entity.Course;
import com.vokennore.entity.Difficulty;
import com.vokennore.entity.Lesson;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.transaction.annotation.Transactional;
import org.junit.jupiter.api.extension.ExtendWith;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = TestJpaConfig.class)
@Transactional
class JpaCourseRepositoryTest {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private LessonRepository lessonRepository;

    @PersistenceContext
    private EntityManager entityManager;

    @Test
    void savesAndFindsCourseById() {
        Course course = new Course(null, "Java Basics", Difficulty.EASY, "Intro course");
        Course saved = courseRepository.save(course);

        Optional<Course> found = courseRepository.findById(saved.getCourseId());

        assertTrue(found.isPresent());
        assertEquals("Java Basics", found.get().getName());
    }

    @Test
    void updatesCourse() {
        Course course = courseRepository.save(new Course(null, "Old Name", Difficulty.EASY, "Old description"));

        course.setName("New Name");
        courseRepository.update(course);

        Course reloaded = courseRepository.findById(course.getCourseId()).orElseThrow();
        assertEquals("New Name", reloaded.getName());
    }

    @Test
    void deletesCourseById() {
        Course course = courseRepository.save(new Course(null, "Temp Course", Difficulty.HARD, "To delete"));
        Long id = course.getCourseId();

        courseRepository.deleteById(id);

        assertTrue(courseRepository.findById(id).isEmpty());
    }

    @Test
    void findsCoursesByDifficultyUsingCriteriaApi() {
        courseRepository.save(new Course(null, "Easy course", Difficulty.EASY, "d1"));
        courseRepository.save(new Course(null, "Hard course", Difficulty.HARD, "d2"));

        List<Course> easyCourses = courseRepository.findByDifficulty(Difficulty.EASY);

        assertFalse(easyCourses.isEmpty());
        assertTrue(easyCourses.stream().allMatch(c -> c.getDifficulty() == Difficulty.EASY));
    }

    @Test
    void fetchesCourseWithLessonsUsingCriteriaApiFetch() {
        Course course = courseRepository.save(new Course(null, "Course with lessons", Difficulty.MEDIUM, "desc"));
        lessonRepository.save(new Lesson(course, "Lesson 1", 1, "content 1"));
        lessonRepository.save(new Lesson(course, "Lesson 2", 2, "content 2"));

        entityManager.flush();
        entityManager.clear();

        Course fetched = courseRepository.findByIdWithLessons(course.getCourseId()).orElseThrow();

        assertEquals(2, fetched.getLessons().size());
    }
}
