package com.vokennore.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.vokennore.dto.HomeworkDto;
import com.vokennore.service.HomeworkService;
import org.springframework.stereotype.Controller;

@Controller
public class HomeworkController extends BaseController {

    private final HomeworkService homeworkService;

    public HomeworkController(HomeworkService homeworkService, ObjectMapper objectMapper) {
        super(objectMapper);
        this.homeworkService = homeworkService;
    }

    public String create(HomeworkDto dto) {
        return toJson(homeworkService.create(dto));
    }

    public String getById(Long id) {
        return toJson(homeworkService.getById(id));
    }

    public String getAll() {
        return toJson(homeworkService.getAll());
    }

    public String update(Long id, HomeworkDto dto) {
        return toJson(homeworkService.update(id, dto));
    }

    public void delete(Long id) {
        homeworkService.delete(id);
    }
}
