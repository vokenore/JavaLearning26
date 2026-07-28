package com.vokennore.service;

import com.vokennore.dto.TaskDto;
import com.vokennore.entity.Task;
import com.vokennore.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    @Autowired
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public TaskDto create(TaskDto dto) {
        Task saved = taskRepository.save(toEntity(dto));
        return toDto(saved);
    }

    public TaskDto getById(Integer taskId) {
        return taskRepository.findById(taskId)
                .map(this::toDto)
                .orElseThrow(() -> new RuntimeException("Task not found: " + taskId));
    }

    public List<TaskDto> getAll() {
        return taskRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public TaskDto update(Integer taskId, TaskDto dto) {
        taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found: " + taskId));
        dto.setTaskId(taskId);
        Task updated = taskRepository.save(toEntity(dto));
        return toDto(updated);
    }

    public void delete(Integer taskId) {
        taskRepository.deleteById(taskId);
    }

    private Task toEntity(TaskDto dto) {
        return new Task(dto.getTaskId(), dto.getLessonId(), dto.getContent(), dto.getRightAnswer());
    }

    private TaskDto toDto(Task entity) {
        return new TaskDto(entity.getTaskId(), entity.getLessonId(), entity.getContent(), entity.getRightAnswer());
    }
}