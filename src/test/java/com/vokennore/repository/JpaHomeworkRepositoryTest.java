package com.vokennore.repository;

import com.vokennore.config.TestJpaConfig;
import com.vokennore.entity.Homework;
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

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = TestJpaConfig.class)
@Transactional
@Commit
@SqlGroup({
        @Sql(scripts = "classpath:sql/homework-setup.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD),
        @Sql(scripts = "classpath:sql/homework-cleanup.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
})
class JpaHomeworkRepositoryTest {

    @Autowired
    private HomeworkRepository homeworkRepository;

    @Autowired
    private LessonRepository lessonRepository;

    @PersistenceContext
    private EntityManager entityManager;

    @Test
    void savesAndFindsHomeworkById() {
        Lesson lesson = lessonRepository.getReference(6002L);
        Homework homework = homeworkRepository.save(new Homework(lesson, "New homework", "New answer"));
        entityManager.flush();

        Homework found = homeworkRepository.findById(homework.getId()).orElseThrow();

        Homework expected = new Homework(null, "New homework", "New answer");
        assertThat(found)
                .usingRecursiveComparison()
                .comparingOnlyFields("content", "answer")
                .isEqualTo(expected);
    }

    @Test
    void updatesHomework() {
        Homework homework = homeworkRepository.findById(6001L).orElseThrow();

        homework.setContent("Updated content");
        homework.setAnswer("Updated answer");
        homeworkRepository.update(homework);
        entityManager.flush();

        Homework reloaded = homeworkRepository.findById(6001L).orElseThrow();

        Homework expected = new Homework(null, "Updated content", "Updated answer");
        assertThat(reloaded)
                .usingRecursiveComparison()
                .comparingOnlyFields("content", "answer")
                .isEqualTo(expected);
    }

    @Test
    void deletesHomeworkById() {
        homeworkRepository.deleteById(6001L);
        entityManager.flush();

        assertTrue(homeworkRepository.findById(6001L).isEmpty());
    }
}
