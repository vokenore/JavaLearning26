package com.vokennore.repository;

import com.vokennore.entity.Course;
import com.vokennore.entity.Difficulty;

import java.util.List;
import java.util.Optional;

public interface CourseRepository {

    Course save(Course course);

    Course update(Course course);

    Optional<Course> findById(Long courseId);

    Course getReference(Long courseId);

    List<Course> findAll();

    void deleteById(Long courseId);

    List<Course> findByDifficulty(Difficulty difficulty);

    Optional<Course> findByIdWithLessons(Long courseId);
}
