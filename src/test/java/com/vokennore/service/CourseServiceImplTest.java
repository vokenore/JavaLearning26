package com.vokennore.service;

import com.vokennore.dto.CourseDto;
import com.vokennore.entity.Course;
import com.vokennore.entity.Difficulty;
import com.vokennore.exception.NotFoundException;
import com.vokennore.repository.CourseRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CourseServiceImplTest {

    @Mock
    private CourseRepository courseRepository;

    private CourseServiceImpl courseService;

    @Test
    void createSavesCourseThroughRepository() {
        courseService = new CourseServiceImpl(courseRepository);
        Course saved = new Course(1L, "Java Basics", Difficulty.EASY, "desc");
        when(courseRepository.save(any(Course.class))).thenReturn(saved);

        CourseDto result = courseService.create(new CourseDto(null, "Java Basics", Difficulty.EASY, "desc"));

        assertEquals(1L, result.getCourseId());
        verify(courseRepository, times(1)).save(any(Course.class));
    }

    @Test
    void getByIdThrowsNotFoundWhenMissing() {
        courseService = new CourseServiceImpl(courseRepository);
        when(courseRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> courseService.getById(99L));
        verify(courseRepository, times(1)).findById(99L);
    }

    @Test
    void updateModifiesExistingCourse() {
        courseService = new CourseServiceImpl(courseRepository);
        Course existing = new Course(1L, "Old", Difficulty.EASY, "old desc");
        when(courseRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(courseRepository.update(existing)).thenReturn(existing);

        CourseDto result = courseService.update(1L, new CourseDto(1L, "New", Difficulty.HARD, "new desc"));

        assertEquals("New", result.getName());
        assertEquals(Difficulty.HARD, result.getDifficulty());
        verify(courseRepository, times(1)).update(existing);
    }

    @Test
    void deleteCallsRepositoryDeleteById() {
        courseService = new CourseServiceImpl(courseRepository);

        courseService.delete(3L);

        verify(courseRepository, times(1)).deleteById(3L);
    }

    @Test
    void getByDifficultyDelegatesToRepository() {
        courseService = new CourseServiceImpl(courseRepository);
        Course course = new Course(1L, "Java Basics", Difficulty.EASY, "desc");
        when(courseRepository.findByDifficulty(Difficulty.EASY)).thenReturn(List.of(course));

        List<CourseDto> result = courseService.getByDifficulty(Difficulty.EASY);

        assertEquals(1, result.size());
        verify(courseRepository, times(1)).findByDifficulty(Difficulty.EASY);
    }
}
