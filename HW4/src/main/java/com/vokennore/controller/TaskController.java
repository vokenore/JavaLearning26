package com.vokennore.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.vokennore.dto.TaskDto;
import com.vokennore.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import java.util.Map;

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

    public String getById(Integer taskId) {
        return toJson(taskService.getById(taskId));
    }

    public String getAll() {
        return toJson(taskService.getAll());
    }

    public String update(Integer taskId, TaskDto dto) {
        return toJson(taskService.update(taskId, dto));
    }

    public String delete(Integer taskId) {
        taskService.delete(taskId);
        return toJson(Map.of("status", "deleted", "taskId", taskId));
    }
}