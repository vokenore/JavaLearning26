package com.vokennore.service;

import com.vokennore.dto.HomeworkDto;

import java.util.List;

public interface HomeworkService {

    HomeworkDto create(HomeworkDto dto);

    HomeworkDto getById(Long lessonId);

    List<HomeworkDto> getAll();

    HomeworkDto update(Long lessonId, HomeworkDto dto);

    void delete(Long lessonId);
}
