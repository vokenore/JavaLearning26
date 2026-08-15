package com.vokennore.service;

import com.vokennore.dto.CourseDto;
import com.vokennore.entity.Difficulty;

import java.util.List;

public interface CourseService {

    CourseDto create(CourseDto dto);

    CourseDto getById(Long courseId);

    List<CourseDto> getAll();

    CourseDto update(Long courseId, CourseDto dto);

    void delete(Long courseId);

    List<CourseDto> getByDifficulty(Difficulty difficulty);

    int countLessons(Long courseId);
}
