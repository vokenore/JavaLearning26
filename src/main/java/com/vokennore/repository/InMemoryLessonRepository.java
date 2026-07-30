package com.vokennore.repository;

import com.vokennore.entity.Lesson;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryLessonRepository implements LessonRepository {

    private final Map<Long, Lesson> storage = new HashMap<>();
    private long idCounter = 0;

    @Override
    public Lesson save(Lesson lesson) {
        if (lesson.getLessonId() == null) {
            idCounter++;
            lesson.setLessonId(idCounter);
        }
        storage.put(lesson.getLessonId(), lesson);
        return lesson;
    }

    @Override
    public Optional<Lesson> findById(Long lessonId) {
        return Optional.ofNullable(storage.get(lessonId));
    }

    @Override
    public List<Lesson> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void deleteById(Long lessonId) {
        storage.remove(lessonId);
    }
}
