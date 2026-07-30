package com.vokennore.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.vokennore.dto.HomeworkDto;
import com.vokennore.service.HomeworkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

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

    public String getById(Long lessonId) {
        return toJson(homeworkService.getById(lessonId));
    }

    public String getAll() {
        return toJson(homeworkService.getAll());
    }

    public String update(Long lessonId, HomeworkDto dto) {
        return toJson(homeworkService.update(lessonId, dto));
    }

    public void delete(Long lessonId) {
        homeworkService.delete(lessonId);
    }
}
