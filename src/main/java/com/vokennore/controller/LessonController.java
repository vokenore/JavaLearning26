package com.vokennore.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.vokennore.dto.LessonDto;
import com.vokennore.service.LessonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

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

    public String getById(Long lessonId) {
        return toJson(lessonService.getById(lessonId));
    }

    public String getAll() {
        return toJson(lessonService.getAll());
    }

    public String update(Long lessonId, LessonDto dto) {
        return toJson(lessonService.update(lessonId, dto));
    }

    public void delete(Long lessonId) {
        lessonService.delete(lessonId);
    }

    public String getByCourseId(Long courseId) {
        return toJson(lessonService.getByCourseId(courseId));
    }

    public String countTasks(Long lessonId) {
        return toJson(lessonService.countTasks(lessonId));
    }
}
