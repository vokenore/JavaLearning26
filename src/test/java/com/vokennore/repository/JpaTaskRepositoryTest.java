package com.vokennore.repository;

import com.vokennore.config.TestJpaConfig;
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

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = TestJpaConfig.class)
@Transactional
@Commit
@SqlGroup({
        @Sql(scripts = "classpath:sql/task-setup.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD),
        @Sql(scripts = "classpath:sql/task-cleanup.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
})
class JpaTaskRepositoryTest {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private LessonRepository lessonRepository;

    @PersistenceContext
    private EntityManager entityManager;

    @Test
    void savesAndFindsTaskById() {
        Lesson lesson = lessonRepository.getReference(5001L);
        Task task = taskRepository.save(new Task(lesson, "New task", "New answer"));
        entityManager.flush();

        Task found = taskRepository.findById(task.getId()).orElseThrow();

        Task expected = new Task(null, "New task", "New answer");
        assertThat(found)
                .usingRecursiveComparison()
                .comparingOnlyFields("content", "rightAnswer")
                .isEqualTo(expected);
    }

    @Test
    void updatesTask() {
        Task task = taskRepository.findById(5001L).orElseThrow();

        task.setContent("Updated content");
        task.setRightAnswer("Updated answer");
        taskRepository.update(task);
        entityManager.flush();

        Task reloaded = taskRepository.findById(5001L).orElseThrow();

        Task expected = new Task(null, "Updated content", "Updated answer");
        assertThat(reloaded)
                .usingRecursiveComparison()
                .comparingOnlyFields("content", "rightAnswer")
                .isEqualTo(expected);
    }

    @Test
    void deletesTaskById() {
        taskRepository.deleteById(5001L);
        entityManager.flush();

        assertTrue(taskRepository.findById(5001L).isEmpty());
    }
}
