package com.vokennore.repository;

import com.vokennore.entity.Lesson;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class LessonRepository {

    private final Map<Integer, Lesson> storage = new HashMap<>();
    private final AtomicInteger idGenerator = new AtomicInteger(0);

    public Lesson save(Lesson lesson) {
        if (lesson.getLessonId() == null) {
            lesson.setLessonId(idGenerator.incrementAndGet());
        }
        storage.put(lesson.getLessonId(), lesson);
        return lesson;
    }

    public Optional<Lesson> findById(Integer lessonId) {
        return Optional.ofNullable(storage.get(lessonId));
    }

    public List<Lesson> findAll() {
        return new ArrayList<>(storage.values());
    }

    public void deleteById(Integer lessonId) {
        storage.remove(lessonId);
    }
}