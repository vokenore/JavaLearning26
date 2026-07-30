package com.vokennore.service;

import com.vokennore.dto.TaskDto;
import com.vokennore.entity.Task;
import com.vokennore.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    @Autowired
    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public TaskDto create(TaskDto dto) {
        Task saved = taskRepository.save(dto.toEntity());
        return TaskDto.fromEntity(saved);
    }

    @Override
    public TaskDto getById(Long taskId) {
        return taskRepository.findById(taskId)
                .map(TaskDto::fromEntity)
                .orElseThrow(() -> new RuntimeException("Task not found: " + taskId));
    }

    @Override
    public List<TaskDto> getAll() {
        return taskRepository.findAll().stream()
                .map(TaskDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public TaskDto update(Long taskId, TaskDto dto) {
        taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found: " + taskId));
        dto.setTaskId(taskId);
        Task updated = taskRepository.save(dto.toEntity());
        return TaskDto.fromEntity(updated);
    }

    @Override
    public void delete(Long taskId) {
        taskRepository.deleteById(taskId);
    }
}
