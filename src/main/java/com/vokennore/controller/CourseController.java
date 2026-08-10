package com.vokennore.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.vokennore.dto.CourseDto;
import com.vokennore.entity.Difficulty;
import com.vokennore.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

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

    public String getById(Long courseId) {
        return toJson(courseService.getById(courseId));
    }

    public String getAll() {
        return toJson(courseService.getAll());
    }

    public String update(Long courseId, CourseDto dto) {
        return toJson(courseService.update(courseId, dto));
    }

    public void delete(Long courseId) {
        courseService.delete(courseId);
    }

    public String getByDifficulty(Difficulty difficulty) {
        return toJson(courseService.getByDifficulty(difficulty));
    }

    public String countLessons(Long courseId) {
        return toJson(courseService.countLessons(courseId));
    }
}
