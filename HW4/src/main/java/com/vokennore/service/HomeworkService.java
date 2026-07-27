package com.vokennore.service;

import com.vokennore.dto.HomeworkDto;
import com.vokennore.entity.Homework;
import com.vokennore.repository.HomeworkRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class HomeworkService {

    private final HomeworkRepository homeworkRepository;

    @Autowired
    public HomeworkService(HomeworkRepository homeworkRepository) {
        this.homeworkRepository = homeworkRepository;
    }

    public HomeworkDto create(HomeworkDto dto) {
        Homework saved = homeworkRepository.save(toEntity(dto));
        return toDto(saved);
    }

    public HomeworkDto getById(Integer lessonId) {
        return homeworkRepository.findById(lessonId)
                .map(this::toDto)
                .orElseThrow(() -> new RuntimeException("Homework not found: " + lessonId));
    }

    public List<HomeworkDto> getAll() {
        return homeworkRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public HomeworkDto update(Integer lessonId, HomeworkDto dto) {
        homeworkRepository.findById(lessonId)
                .orElseThrow(() -> new RuntimeException("Homework not found: " + lessonId));
        dto.setLessonId(lessonId);
        Homework updated = homeworkRepository.save(toEntity(dto));
        return toDto(updated);
    }

    public void delete(Integer lessonId) {
        homeworkRepository.deleteById(lessonId);
    }

    private Homework toEntity(HomeworkDto dto) {
        return new Homework(dto.getLessonId(), dto.getContent(), dto.getAnswer());
    }

    private HomeworkDto toDto(Homework entity) {
        return new HomeworkDto(entity.getLessonId(), entity.getContent(), entity.getAnswer());
    }
}