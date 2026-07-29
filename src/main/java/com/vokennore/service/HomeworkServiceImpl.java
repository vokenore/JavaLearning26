package com.vokennore.service;

import com.vokennore.dto.HomeworkDto;
import com.vokennore.entity.Homework;
import com.vokennore.repository.HomeworkRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class HomeworkServiceImpl implements HomeworkService {

    private final HomeworkRepository homeworkRepository;

    @Autowired
    public HomeworkServiceImpl(HomeworkRepository homeworkRepository) {
        this.homeworkRepository = homeworkRepository;
    }

    @Override
    public HomeworkDto create(HomeworkDto dto) {
        Homework saved = homeworkRepository.save(dto.toEntity());
        return HomeworkDto.fromEntity(saved);
    }

    @Override
    public HomeworkDto getById(Long lessonId) {
        return homeworkRepository.findById(lessonId)
                .map(HomeworkDto::fromEntity)
                .orElseThrow(() -> new RuntimeException("Homework not found: " + lessonId));
    }

    @Override
    public List<HomeworkDto> getAll() {
        return homeworkRepository.findAll().stream()
                .map(HomeworkDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public HomeworkDto update(Long lessonId, HomeworkDto dto) {
        homeworkRepository.findById(lessonId)
                .orElseThrow(() -> new RuntimeException("Homework not found: " + lessonId));
        dto.setLessonId(lessonId);
        Homework updated = homeworkRepository.save(dto.toEntity());
        return HomeworkDto.fromEntity(updated);
    }

    @Override
    public void delete(Long lessonId) {
        homeworkRepository.deleteById(lessonId);
    }
}
