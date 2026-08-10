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
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = TestJpaConfig.class)
@Transactional
class JpaLessonRepositoryTest {

    @Autowired
    private LessonRepository lessonRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private TaskRepository taskRepository;

    @PersistenceContext
    private EntityManager entityManager;

    @Test
    void savesAndFindsLessonById() {
        Course course = courseRepository.save(new Course(null, "Course A", Difficulty.EASY, "desc"));
        Lesson lesson = lessonRepository.save(new Lesson(course, "Lesson A", 1, "content"));

        assertTrue(lessonRepository.findById(lesson.getLessonId()).isPresent());
    }

    @Test
    void findsLessonsByCourseIdUsingJpql() {
        Course course = courseRepository.save(new Course(null, "Course B", Difficulty.MEDIUM, "desc"));
        lessonRepository.save(new Lesson(course, "Lesson 1", 1, "content 1"));
        lessonRepository.save(new Lesson(course, "Lesson 2", 2, "content 2"));

        List<Lesson> lessons = lessonRepository.findByCourseId(course.getCourseId());

        assertEquals(2, lessons.size());
    }

    @Test
    void fetchesLessonWithTasksUsingJpqlFetchJoin() {
        Course course = courseRepository.save(new Course(null, "Course C", Difficulty.HARD, "desc"));
        Lesson lesson = lessonRepository.save(new Lesson(course, "Lesson with tasks", 1, "content"));
        taskRepository.save(new Task(lesson, "Task 1", "Answer 1"));
        taskRepository.save(new Task(lesson, "Task 2", "Answer 2"));

        entityManager.flush();
        entityManager.clear();

        Lesson fetched = lessonRepository.findByIdWithTasks(lesson.getLessonId()).orElseThrow();

        assertEquals(2, fetched.getTasks().size());
    }
}
