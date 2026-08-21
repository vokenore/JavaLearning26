package com.vokennore.controller;

import com.vokennore.dto.LessonDto;
import com.vokennore.service.LessonService;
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
@RequestMapping("/api/lessons")
public class LessonController {

    private final LessonService lessonService;

    public LessonController(LessonService lessonService) {
        this.lessonService = lessonService;
    }

    @PostMapping
    public LessonDto create(@RequestBody LessonDto dto) {
        return lessonService.create(dto);
    }

    @GetMapping("/{id}")
    public LessonDto getById(@PathVariable("id") Long id) {
        return lessonService.getById(id);
    }

    @GetMapping
    public List<LessonDto> getAll(@RequestParam(value = "courseId", required = false) Long courseId) {
        if (courseId != null) {
            return lessonService.getByCourseId(courseId);
        }
        return lessonService.getAll();
    }

    @PutMapping("/{id}")
    public LessonDto update(@PathVariable("id") Long id, @RequestBody LessonDto dto) {
        return lessonService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") Long id) {
        lessonService.delete(id);
    }

    @GetMapping("/{id}/tasks-count")
    public int countTasks(@PathVariable("id") Long id) {
        return lessonService.countTasks(id);
    }
}
