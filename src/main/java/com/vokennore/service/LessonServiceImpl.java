package com.vokennore.service;

import com.vokennore.dto.LessonDto;
import com.vokennore.entity.Lesson;
import com.vokennore.repository.LessonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LessonServiceImpl implements LessonService {

    private final LessonRepository lessonRepository;

    @Autowired
    public LessonServiceImpl(LessonRepository lessonRepository) {
        this.lessonRepository = lessonRepository;
    }

    @Override
    public LessonDto create(LessonDto dto) {
        Lesson saved = lessonRepository.save(dto.toEntity());
        return LessonDto.fromEntity(saved);
    }

    @Override
    public LessonDto getById(Long lessonId) {
        return lessonRepository.findById(lessonId)
                .map(LessonDto::fromEntity)
                .orElseThrow(() -> new RuntimeException("Lesson not found: " + lessonId));
    }

    @Override
    public List<LessonDto> getAll() {
        return lessonRepository.findAll().stream()
                .map(LessonDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public LessonDto update(Long lessonId, LessonDto dto) {
        lessonRepository.findById(lessonId)
                .orElseThrow(() -> new RuntimeException("Lesson not found: " + lessonId));
        dto.setLessonId(lessonId);
        Lesson updated = lessonRepository.save(dto.toEntity());
        return LessonDto.fromEntity(updated);
    }

    @Override
    public void delete(Long lessonId) {
        lessonRepository.deleteById(lessonId);
    }
}
