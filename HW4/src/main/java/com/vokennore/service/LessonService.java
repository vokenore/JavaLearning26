package com.vokennore.service;

import com.vokennore.dto.LessonDto;
import com.vokennore.entity.Lesson;
import com.vokennore.repository.LessonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LessonService {

    private final LessonRepository lessonRepository;

    @Autowired
    public LessonService(LessonRepository lessonRepository) {
        this.lessonRepository = lessonRepository;
    }

    public LessonDto create(LessonDto dto) {
        Lesson saved = lessonRepository.save(toEntity(dto));
        return toDto(saved);
    }

    public LessonDto getById(Integer lessonId) {
        return lessonRepository.findById(lessonId)
                .map(this::toDto)
                .orElseThrow(() -> new RuntimeException("Lesson not found: " + lessonId));
    }

    public List<LessonDto> getAll() {
        return lessonRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public LessonDto update(Integer lessonId, LessonDto dto) {
        lessonRepository.findById(lessonId)
                .orElseThrow(() -> new RuntimeException("Lesson not found: " + lessonId));
        dto.setLessonId(lessonId);
        Lesson updated = lessonRepository.save(toEntity(dto));
        return toDto(updated);
    }

    public void delete(Integer lessonId) {
        lessonRepository.deleteById(lessonId);
    }

    private Lesson toEntity(LessonDto dto) {
        return new Lesson(dto.getLessonId(), dto.getCourseId(), dto.getName(), dto.getChapter(), dto.getContent());
    }

    private LessonDto toDto(Lesson entity) {
        return new LessonDto(entity.getLessonId(), entity.getCourseId(), entity.getName(),
                entity.getChapter(), entity.getContent());
    }
}