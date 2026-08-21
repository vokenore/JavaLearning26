package com.vokennore.controller;

import com.vokennore.dto.CourseDto;
import com.vokennore.entity.Difficulty;
import com.vokennore.service.CourseService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping
    public CourseDto create(@RequestBody CourseDto dto) {
        return courseService.create(dto);
    }

    @GetMapping("/{id}")
    public CourseDto getById(@PathVariable("id") Long id) {
        return courseService.getById(id);
    }

    @GetMapping
    public List<CourseDto> getAll(@RequestParam(value = "difficulty", required = false) Difficulty difficulty) {
        if (difficulty != null) {
            return courseService.getByDifficulty(difficulty);
        }
        return courseService.getAll();
    }

    @PutMapping("/{id}")
    public CourseDto update(@PathVariable("id") Long id, @RequestBody CourseDto dto) {
        return courseService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") Long id) {
        courseService.delete(id);
    }

    @GetMapping("/{id}/lessons-count")
    public int countLessons(@PathVariable("id") Long id) {
        return courseService.countLessons(id);
    }
}
