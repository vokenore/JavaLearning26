package com.vokennore.controller;

import com.vokennore.dto.HomeworkDto;
import com.vokennore.service.HomeworkService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/homeworks")
public class HomeworkController {

    private final HomeworkService homeworkService;

    public HomeworkController(HomeworkService homeworkService) {
        this.homeworkService = homeworkService;
    }

    @PostMapping
    public HomeworkDto create(@RequestBody HomeworkDto dto) {
        return homeworkService.create(dto);
    }

    @GetMapping("/{id}")
    public HomeworkDto getById(@PathVariable("id") Long id) {
        return homeworkService.getById(id);
    }

    @GetMapping
    public List<HomeworkDto> getAll() {
        return homeworkService.getAll();
    }

    @PutMapping("/{id}")
    public HomeworkDto update(@PathVariable("id") Long id, @RequestBody HomeworkDto dto) {
        return homeworkService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") Long id) {
        homeworkService.delete(id);
    }
}
