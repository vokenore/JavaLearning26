package com.vokennore.service;

import com.vokennore.dto.CourseDto;

import java.util.List;

public interface CourseService {

    CourseDto create(CourseDto dto);

    CourseDto getById(Long courseId);

    List<CourseDto> getAll();

    CourseDto update(Long courseId, CourseDto dto);

    void delete(Long courseId);
}
