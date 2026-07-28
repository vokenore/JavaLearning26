package com.vokennore.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.vokennore.dto.LessonDto;
import com.vokennore.service.LessonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import java.util.Map;

@Controller
public class LessonController extends BaseController {

    private final LessonService lessonService;

    @Autowired
    public LessonController(LessonService lessonService, ObjectMapper objectMapper) {
        super(objectMapper);
        this.lessonService = lessonService;
    }

    public String create(LessonDto dto) {
        return toJson(lessonService.create(dto));
    }

    public String getById(Integer lessonId) {
        return toJson(lessonService.getById(lessonId));
    }

    public String getAll() {
        return toJson(lessonService.getAll());
    }

    public String update(Integer lessonId, LessonDto dto) {
        return toJson(lessonService.update(lessonId, dto));
    }

    public String delete(Integer lessonId) {
        lessonService.delete(lessonId);
        return toJson(Map.of("status", "deleted", "lessonId", lessonId));
    }
}