package com.vokennore.service;

import com.vokennore.dto.HomeworkDto;
import com.vokennore.entity.Course;
import com.vokennore.entity.Difficulty;
import com.vokennore.entity.Homework;
import com.vokennore.entity.Lesson;
import com.vokennore.exception.NotFoundException;
import com.vokennore.repository.HomeworkRepository;
import com.vokennore.repository.LessonRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.lang.reflect.Field;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class HomeworkServiceImplTest {

    @Mock
    private HomeworkRepository homeworkRepository;

    @Mock
    private LessonRepository lessonRepository;

    private HomeworkServiceImpl homeworkService;

    @Test
    void createUsesLessonReferenceAndSavesHomework() throws Exception {
        homeworkService = new HomeworkServiceImpl(homeworkRepository, lessonRepository);
        Course course = new Course(1L, "Java Basics", Difficulty.EASY, "desc");
        Lesson lesson = new Lesson(course, "Variables", 1, "content");
        Homework saved = new Homework(lesson, "Write code", "Sample");
        setId(saved, 30L);
        when(lessonRepository.getReference(1L)).thenReturn(lesson);
        when(homeworkRepository.save(any(Homework.class))).thenReturn(saved);

        HomeworkDto result = homeworkService.create(new HomeworkDto(null, 1L, "Write code", "Sample"));

        assertEquals(30L, result.getId());
        verify(lessonRepository, times(1)).getReference(1L);
        verify(homeworkRepository, times(1)).save(any(Homework.class));
    }

    @Test
    void getByIdThrowsNotFoundWhenMissing() {
        homeworkService = new HomeworkServiceImpl(homeworkRepository, lessonRepository);
        when(homeworkRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> homeworkService.getById(99L));
        verify(homeworkRepository, times(1)).findById(99L);
    }

    @Test
    void deleteCallsRepositoryDeleteById() {
        homeworkService = new HomeworkServiceImpl(homeworkRepository, lessonRepository);

        homeworkService.delete(8L);

        verify(homeworkRepository, times(1)).deleteById(8L);
    }

    private void setId(Homework homework, Long id) throws Exception {
        Field field = Homework.class.getDeclaredField("id");
        field.setAccessible(true);
        field.set(homework, id);
    }
}
