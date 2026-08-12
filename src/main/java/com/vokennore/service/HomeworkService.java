package com.vokennore.service;

import com.vokennore.dto.HomeworkDto;

import java.util.List;

public interface HomeworkService {

    HomeworkDto create(HomeworkDto dto);

    HomeworkDto getById(Long id);

    List<HomeworkDto> getAll();

    HomeworkDto update(Long id, HomeworkDto dto);

    void delete(Long id);
}
