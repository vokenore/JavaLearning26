package com.vokennore.repository;

import com.vokennore.entity.Course;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class CourseRepository {

    private final Map<Integer, Course> storage = new HashMap<>();
    private final AtomicInteger idGenerator = new AtomicInteger(0);

    public Course save(Course course) {
        if (course.getCourseId() == null) {
            course.setCourseId(idGenerator.incrementAndGet());
        }
        storage.put(course.getCourseId(), course);
        return course;
    }

    public Optional<Course> findById(Integer courseId) {
        return Optional.ofNullable(storage.get(courseId));
    }

    public List<Course> findAll() {
        return new ArrayList<>(storage.values());
    }

    public void deleteById(Integer courseId) {
        storage.remove(courseId);
    }
}