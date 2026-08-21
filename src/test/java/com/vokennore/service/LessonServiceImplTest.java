package com.vokennore.service;

import com.vokennore.dto.LessonDto;
import com.vokennore.entity.Course;
import com.vokennore.entity.Difficulty;
import com.vokennore.entity.Lesson;
import com.vokennore.exception.NotFoundException;
import com.vokennore.repository.CourseRepository;
import com.vokennore.repository.LessonRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LessonServiceImplTest {

    @Mock
    private LessonRepository lessonRepository;

    @Mock
    private CourseRepository courseRepository;

    private LessonServiceImpl lessonService;

    @Test
    void createUsesCourseReferenceAndSavesLesson() {
        lessonService = new LessonServiceImpl(lessonRepository, courseRepository);
        Course course = new Course(1L, "Java Basics", Difficulty.EASY, "desc");
        Lesson saved = new Lesson(course, "Variables", 1, "content");
        saved.setId(10L);
        when(courseRepository.getReference(1L)).thenReturn(course);
        when(lessonRepository.save(any(Lesson.class))).thenReturn(saved);

        LessonDto result = lessonService.create(new LessonDto(null, 1L, "Variables", 1, "content"));

        assertEquals(10L, result.getLessonId());
        verify(courseRepository, times(1)).getReference(1L);
        verify(lessonRepository, times(1)).save(any(Lesson.class));
    }

    @Test
    void getByIdThrowsNotFoundWhenMissing() {
        lessonService = new LessonServiceImpl(lessonRepository, courseRepository);
        when(lessonRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> lessonService.getById(99L));
        verify(lessonRepository, times(1)).findById(99L);
    }

    @Test
    void deleteCallsRepositoryDeleteById() {
        lessonService = new LessonServiceImpl(lessonRepository, courseRepository);

        lessonService.delete(4L);

        verify(lessonRepository, times(1)).deleteById(4L);
    }

    @Test
    void getByCourseIdDelegatesToRepository() {
        lessonService = new LessonServiceImpl(lessonRepository, courseRepository);
        Course course = new Course(1L, "Java Basics", Difficulty.EASY, "desc");
        Lesson lesson = new Lesson(course, "Variables", 1, "content");
        lesson.setId(10L);
        when(lessonRepository.findByCourseId(1L)).thenReturn(java.util.List.of(lesson));

        var result = lessonService.getByCourseId(1L);

        assertEquals(1, result.size());
        verify(lessonRepository, times(1)).findByCourseId(1L);
    }
}
