package com.vokennore.repository;

import com.vokennore.entity.Course;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryCourseRepository implements CourseRepository {

    private final Map<Long, Course> storage = new HashMap<>();
    private long idCounter = 0;

    @Override
    public Course save(Course course) {
        if (course.getCourseId() == null) {
            idCounter++;
            course.setCourseId(idCounter);
        }
        storage.put(course.getCourseId(), course);
        return course;
    }

    @Override
    public Optional<Course> findById(Long courseId) {
        return Optional.ofNullable(storage.get(courseId));
    }

    @Override
    public List<Course> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void deleteById(Long courseId) {
        storage.remove(courseId);
    }
}
