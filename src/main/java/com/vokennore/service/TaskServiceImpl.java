package com.vokennore.service;

import com.vokennore.dto.TaskDto;
import com.vokennore.entity.Lesson;
import com.vokennore.entity.Task;
import com.vokennore.repository.LessonRepository;
import com.vokennore.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final LessonRepository lessonRepository;

    @Autowired
    public TaskServiceImpl(TaskRepository taskRepository, LessonRepository lessonRepository) {
        this.taskRepository = taskRepository;
        this.lessonRepository = lessonRepository;
    }

    @Override
    @Transactional
    public TaskDto create(TaskDto dto) {
        Lesson lesson = lessonRepository.getReference(dto.getLessonId());
        Task entity = new Task(lesson, dto.getContent(), dto.getRightAnswer());
        Task saved = taskRepository.save(entity);
        return TaskDto.fromEntity(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public TaskDto getById(Long taskId) {
        return taskRepository.findById(taskId)
                .map(TaskDto::fromEntity)
                .orElseThrow(() -> new RuntimeException("Task not found: " + taskId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskDto> getAll() {
        return taskRepository.findAll().stream()
                .map(TaskDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public TaskDto update(Long taskId, TaskDto dto) {
        Task existing = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found: " + taskId));
        existing.setLesson(lessonRepository.getReference(dto.getLessonId()));
        existing.setContent(dto.getContent());
        existing.setRightAnswer(dto.getRightAnswer());
        Task updated = taskRepository.update(existing);
        return TaskDto.fromEntity(updated);
    }

    @Override
    @Transactional
    public void delete(Long taskId) {
        taskRepository.deleteById(taskId);
    }
}
