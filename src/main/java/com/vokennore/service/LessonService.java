package com.vokennore.service;

import com.vokennore.dto.LessonDto;

import java.util.List;

public interface LessonService {

    LessonDto create(LessonDto dto);

    LessonDto getById(Long lessonId);

    List<LessonDto> getAll();

    LessonDto update(Long lessonId, LessonDto dto);

    void delete(Long lessonId);

    List<LessonDto> getByCourseId(Long courseId);

    int countTasks(Long lessonId);
}
