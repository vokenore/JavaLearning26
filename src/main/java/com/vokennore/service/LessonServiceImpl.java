package com.vokennore.service;

import com.vokennore.dto.LessonDto;
import com.vokennore.entity.Course;
import com.vokennore.entity.Lesson;
import com.vokennore.repository.CourseRepository;
import com.vokennore.repository.LessonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LessonServiceImpl implements LessonService {

    private final LessonRepository lessonRepository;
    private final CourseRepository courseRepository;

    @Autowired
    public LessonServiceImpl(LessonRepository lessonRepository, CourseRepository courseRepository) {
        this.lessonRepository = lessonRepository;
        this.courseRepository = courseRepository;
    }

    @Override
    @Transactional
    public LessonDto create(LessonDto dto) {
        Course course = courseRepository.getReference(dto.getCourseId());
        Lesson entity = new Lesson(course, dto.getName(), dto.getChapter(), dto.getContent());
        Lesson saved = lessonRepository.save(entity);
        return LessonDto.fromEntity(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public LessonDto getById(Long lessonId) {
        return lessonRepository.findById(lessonId)
                .map(LessonDto::fromEntity)
                .orElseThrow(() -> new RuntimeException("Lesson not found: " + lessonId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<LessonDto> getAll() {
        return lessonRepository.findAll().stream()
                .map(LessonDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public LessonDto update(Long lessonId, LessonDto dto) {
        Lesson existing = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new RuntimeException("Lesson not found: " + lessonId));
        existing.setCourse(courseRepository.getReference(dto.getCourseId()));
        existing.setName(dto.getName());
        existing.setChapter(dto.getChapter());
        existing.setContent(dto.getContent());
        Lesson updated = lessonRepository.update(existing);
        return LessonDto.fromEntity(updated);
    }

    @Override
    @Transactional
    public void delete(Long lessonId) {
        lessonRepository.deleteById(lessonId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LessonDto> getByCourseId(Long courseId) {
        return lessonRepository.findByCourseId(courseId).stream()
                .map(LessonDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public int countTasks(Long lessonId) {
        Lesson lesson = lessonRepository.findByIdWithTasks(lessonId)
                .orElseThrow(() -> new RuntimeException("Lesson not found: " + lessonId));
        return lesson.getTasks().size();
    }
}
