package com.vokennore.service;

import com.vokennore.dto.TaskDto;

import java.util.List;

public interface TaskService {

    TaskDto create(TaskDto dto);

    TaskDto getById(Long taskId);

    List<TaskDto> getAll();

    TaskDto update(Long taskId, TaskDto dto);

    void delete(Long taskId);
}
