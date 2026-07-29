package com.vokennore.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.vokennore.dto.TaskDto;
import com.vokennore.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class TaskController extends BaseController {

    private final TaskService taskService;

    @Autowired
    public TaskController(TaskService taskService, ObjectMapper objectMapper) {
        super(objectMapper);
        this.taskService = taskService;
    }

    public String create(TaskDto dto) {
        return toJson(taskService.create(dto));
    }

    public String getById(Long taskId) {
        return toJson(taskService.getById(taskId));
    }

    public String getAll() {
        return toJson(taskService.getAll());
    }

    public String update(Long taskId, TaskDto dto) {
        return toJson(taskService.update(taskId, dto));
    }

    public void delete(Long taskId) {
        taskService.delete(taskId);
    }
}
