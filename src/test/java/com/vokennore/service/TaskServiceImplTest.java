package com.vokennore.service;

import com.vokennore.dto.TaskDto;
import com.vokennore.entity.Course;
import com.vokennore.entity.Difficulty;
import com.vokennore.entity.Lesson;
import com.vokennore.entity.Task;
import com.vokennore.exception.NotFoundException;
import com.vokennore.repository.LessonRepository;
import com.vokennore.repository.TaskRepository;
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
class TaskServiceImplTest {

    @Mock
    private TaskRepository taskRepository;

    @Mock
    private LessonRepository lessonRepository;

    private TaskServiceImpl taskService;

    @Test
    void createUsesLessonReferenceAndSavesTask() {
        taskService = new TaskServiceImpl(taskRepository, lessonRepository);
        Course course = new Course(1L, "Java Basics", Difficulty.EASY, "desc");
        Lesson lesson = new Lesson(course, "Variables", 1, "content");
        Task saved = new Task(lesson, "What is a variable?", "Answer");
        saved.setId(20L);
        when(lessonRepository.getReference(1L)).thenReturn(lesson);
        when(taskRepository.save(any(Task.class))).thenReturn(saved);

        TaskDto result = taskService.create(new TaskDto(null, 1L, "What is a variable?", "Answer"));

        assertEquals(20L, result.getTaskId());
        verify(lessonRepository, times(1)).getReference(1L);
        verify(taskRepository, times(1)).save(any(Task.class));
    }

    @Test
    void getByIdThrowsNotFoundWhenMissing() {
        taskService = new TaskServiceImpl(taskRepository, lessonRepository);
        when(taskRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> taskService.getById(99L));
        verify(taskRepository, times(1)).findById(99L);
    }

    @Test
    void deleteCallsRepositoryDeleteById() {
        taskService = new TaskServiceImpl(taskRepository, lessonRepository);

        taskService.delete(7L);

        verify(taskRepository, times(1)).deleteById(7L);
    }
}
