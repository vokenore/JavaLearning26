package com.vokennore.repository;

import com.vokennore.entity.Course;

import java.util.List;
import java.util.Optional;

public interface CourseRepository {

    Course save(Course course);

    Optional<Course> findById(Long courseId);

    List<Course> findAll();

    void deleteById(Long courseId);
}
