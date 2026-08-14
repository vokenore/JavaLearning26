package com.vokennore.repository;

import com.vokennore.config.TestJpaConfig;
import com.vokennore.entity.Course;
import com.vokennore.entity.Difficulty;
import com.vokennore.entity.Lesson;
import com.vokennore.entity.Task;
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

        Lesson found = lessonRepository.findById(lesson.getId()).orElseThrow();

        Lesson expected = new Lesson(null, "Lesson A", 1, "content");
        assertThat(found)
                .usingRecursiveComparison()
                .comparingOnlyFields("name", "chapter", "content")
                .isEqualTo(expected);
    }

    @Test
    void findsLessonsByCourseIdUsingJpql() {
        List<Lesson> lessons = lessonRepository.findByCourseId(2001L);

        assertThat(lessons).hasSize(2);
        assertTrue(lessons.stream().allMatch(l -> l.getCourse().getId().equals(2001L)));
    }

    @Test
    void fetchesLessonWithTasksUsingJpqlFetchJoin() {
        Lesson fetched = lessonRepository.findByIdWithTasks(2003L).orElseThrow();

        assertThat(fetched.getTasks()).hasSize(2);

        Task firstTask = fetched.getTasks().stream()
                .filter(t -> t.getId().equals(2001L))
                .findFirst()
                .orElseThrow();
        Task expectedFirst = new Task(null, "Task 1", "Answer 1");
        assertThat(firstTask)
                .usingRecursiveComparison()
                .comparingOnlyFields("content", "rightAnswer")
                .isEqualTo(expectedFirst);

        Task secondTask = fetched.getTasks().stream()
                .filter(t -> t.getId().equals(2002L))
                .findFirst()
                .orElseThrow();
        Task expectedSecond = new Task(null, "Task 2", "Answer 2");
        assertThat(secondTask)
                .usingRecursiveComparison()
                .comparingOnlyFields("content", "rightAnswer")
                .isEqualTo(expectedSecond);
    }
}
