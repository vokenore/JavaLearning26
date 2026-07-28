package com.vokennore.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.vokennore.dto.HomeworkDto;
import com.vokennore.service.HomeworkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import java.util.Map;

@Controller
public class HomeworkController extends BaseController {

    private final HomeworkService homeworkService;

    @Autowired
    public HomeworkController(HomeworkService homeworkService, ObjectMapper objectMapper) {
        super(objectMapper);
        this.homeworkService = homeworkService;
    }

    public String create(HomeworkDto dto) {
        return toJson(homeworkService.create(dto));
    }

    public String getById(Integer lessonId) {
        return toJson(homeworkService.getById(lessonId));
    }

    public String getAll() {
        return toJson(homeworkService.getAll());
    }

    public String update(Integer lessonId, HomeworkDto dto) {
        return toJson(homeworkService.update(lessonId, dto));
    }

    public String delete(Integer lessonId) {
        homeworkService.delete(lessonId);
        return toJson(Map.of("status", "deleted", "lessonId", lessonId));
    }
}