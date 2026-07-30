package com.vokennore.service;

import com.vokennore.dto.CourseDto;
import com.vokennore.entity.Course;
import com.vokennore.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
    public CourseDto create(CourseDto dto) {
        Course saved = courseRepository.save(dto.toEntity());
        return CourseDto.fromEntity(saved);
    }

    @Override
    public CourseDto getById(Long courseId) {
        return courseRepository.findById(courseId)
                .map(CourseDto::fromEntity)
                .orElseThrow(() -> new RuntimeException("Course not found: " + courseId));
    }

    @Override
    public List<CourseDto> getAll() {
        return courseRepository.findAll().stream()
                .map(CourseDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public CourseDto update(Long courseId, CourseDto dto) {
        courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found: " + courseId));
        dto.setCourseId(courseId);
        Course updated = courseRepository.save(dto.toEntity());
        return CourseDto.fromEntity(updated);
    }

    @Override
    public void delete(Long courseId) {
        courseRepository.deleteById(courseId);
    }
}
