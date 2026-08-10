package com.vokennore.service;

import com.vokennore.dto.CourseDto;
import com.vokennore.entity.Course;
import com.vokennore.entity.Difficulty;
import com.vokennore.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    @Autowired
    public CourseServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    @Transactional
    public CourseDto create(CourseDto dto) {
        Course entity = new Course(null, dto.getName(), dto.getDifficulty(), dto.getDescription());
        Course saved = courseRepository.save(entity);
        return CourseDto.fromEntity(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public CourseDto getById(Long courseId) {
        return courseRepository.findById(courseId)
                .map(CourseDto::fromEntity)
                .orElseThrow(() -> new RuntimeException("Course not found: " + courseId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<CourseDto> getAll() {
        return courseRepository.findAll().stream()
                .map(CourseDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public CourseDto update(Long courseId, CourseDto dto) {
        Course existing = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found: " + courseId));
        existing.setName(dto.getName());
        existing.setDifficulty(dto.getDifficulty());
        existing.setDescription(dto.getDescription());
        Course updated = courseRepository.update(existing);
        return CourseDto.fromEntity(updated);
    }

    @Override
    @Transactional
    public void delete(Long courseId) {
        courseRepository.deleteById(courseId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CourseDto> getByDifficulty(Difficulty difficulty) {
        return courseRepository.findByDifficulty(difficulty).stream()
                .map(CourseDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public int countLessons(Long courseId) {
        Course course = courseRepository.findByIdWithLessons(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found: " + courseId));
        return course.getLessons().size();
    }
}
