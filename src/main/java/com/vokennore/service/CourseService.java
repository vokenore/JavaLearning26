package com.vokennore.service;

import com.vokennore.dto.CourseDto;
import com.vokennore.entity.Course;
import com.vokennore.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    @Autowired
    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public CourseDto create(CourseDto dto) {
        Course saved = courseRepository.save(toEntity(dto));
        return toDto(saved);
    }

    public CourseDto getById(Integer courseId) {
        return courseRepository.findById(courseId)
                .map(this::toDto)
                .orElseThrow(() -> new RuntimeException("Course not found: " + courseId));
    }

    public List<CourseDto> getAll() {
        return courseRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public CourseDto update(Integer courseId, CourseDto dto) {
        courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found: " + courseId));
        dto.setCourseId(courseId);
        Course updated = courseRepository.save(toEntity(dto));
        return toDto(updated);
    }

    public void delete(Integer courseId) {
        courseRepository.deleteById(courseId);
    }

    private Course toEntity(CourseDto dto) {
        return new Course(dto.getCourseId(), dto.getName(), dto.getDifficulty(), dto.getDescription());
    }

    private CourseDto toDto(Course entity) {
        return new CourseDto(entity.getCourseId(), entity.getName(), entity.getDifficulty(), entity.getDescription());
    }
}