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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = TestJpaConfig.class)
@Transactional
@Commit
@SqlGroup({
        @Sql(scripts = "classpath:sql/lesson-setup.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD),
        @Sql(scripts = "classpath:sql/lesson-cleanup.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
})
class JpaLessonRepositoryTest {

    @Autowired
    private LessonRepository lessonRepository;

    @Autowired
    private CourseRepository courseRepository;

    @PersistenceContext
    private EntityManager entityManager;

    @Test
    void savesAndFindsLessonById() {
        Course course = courseRepository.save(new Course(null, "Course A", Difficulty.EASY, "desc"));
        Lesson lesson = lessonRepository.save(new Lesson(course, "Lesson A", 1, "content"));
        entityManager.flush();

        assertTrue(lessonRepository.findById(lesson.getId()).isPresent());
    }

    @Test
    void findsLessonsByCourseIdUsingJpql() {
        List<Lesson> lessons = lessonRepository.findByCourseId(2001L);

        assertEquals(2, lessons.size());
    }

    @Test
    void fetchesLessonWithTasksUsingJpqlFetchJoin() {
        Lesson fetched = lessonRepository.findByIdWithTasks(2003L).orElseThrow();

        assertEquals(2, fetched.getTasks().size());
    }
}
