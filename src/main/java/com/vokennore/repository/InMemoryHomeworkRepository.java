package com.vokennore.repository;

import com.vokennore.entity.Homework;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryHomeworkRepository implements HomeworkRepository {

    private final Map<Long, Homework> storage = new HashMap<>();

    @Override
    public Homework save(Homework homework) {
        storage.put(homework.getLessonId(), homework);
        return homework;
    }

    @Override
    public Optional<Homework> findById(Long lessonId) {
        return Optional.ofNullable(storage.get(lessonId));
    }

    @Override
    public List<Homework> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void deleteById(Long lessonId) {
        storage.remove(lessonId);
    }
}
