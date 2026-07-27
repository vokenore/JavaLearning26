package com.vokennore.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.vokennore.dto.CourseDto;
import com.vokennore.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import java.util.Map;

@Controller
public class CourseController extends BaseController {

    private final CourseService courseService;

    @Autowired
    public CourseController(CourseService courseService, ObjectMapper objectMapper) {
        super(objectMapper);
        this.courseService = courseService;
    }

    public String create(CourseDto dto) {
        return toJson(courseService.create(dto));
    }

    public String getById(Integer courseId) {
        return toJson(courseService.getById(courseId));
    }

    public String getAll() {
        return toJson(courseService.getAll());
    }

    public String update(Integer courseId, CourseDto dto) {
        return toJson(courseService.update(courseId, dto));
    }

    public String delete(Integer courseId) {
        courseService.delete(courseId);
        return toJson(Map.of("status", "deleted", "courseId", courseId));
    }
}