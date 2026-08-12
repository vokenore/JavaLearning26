package com.vokennore.service;

import com.vokennore.dto.HomeworkDto;
import com.vokennore.entity.Homework;
import com.vokennore.entity.Lesson;
import com.vokennore.exception.NotFoundException;
import com.vokennore.repository.HomeworkRepository;
import com.vokennore.repository.LessonRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class HomeworkServiceImpl implements HomeworkService {

    private final HomeworkRepository homeworkRepository;
    private final LessonRepository lessonRepository;

    public HomeworkServiceImpl(HomeworkRepository homeworkRepository, LessonRepository lessonRepository) {
        this.homeworkRepository = homeworkRepository;
        this.lessonRepository = lessonRepository;
    }

    @Override
    @Transactional
    public HomeworkDto create(HomeworkDto dto) {
        Lesson lesson = lessonRepository.getReference(dto.getLessonId());
        Homework entity = new Homework(lesson, dto.getContent(), dto.getAnswer());
        Homework saved = homeworkRepository.save(entity);
        return HomeworkDto.fromEntity(saved);
    }

    @Override
    public HomeworkDto getById(Long id) {
        return homeworkRepository.findById(id)
                .map(HomeworkDto::fromEntity)
                .orElseThrow(() -> new NotFoundException(id));
    }

    @Override
    public List<HomeworkDto> getAll() {
        return homeworkRepository.findAll().stream()
                .map(HomeworkDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public HomeworkDto update(Long id, HomeworkDto dto) {
        Homework existing = homeworkRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(id));
        existing.setLesson(lessonRepository.getReference(dto.getLessonId()));
        existing.setContent(dto.getContent());
        existing.setAnswer(dto.getAnswer());
        Homework updated = homeworkRepository.update(existing);
        return HomeworkDto.fromEntity(updated);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        homeworkRepository.deleteById(id);
    }
}
