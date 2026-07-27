package com.vokennore.repository;

import com.vokennore.entity.Homework;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class HomeworkRepository {

    private final Map<Integer, Homework> storage = new HashMap<>();

    public Homework save(Homework homework) {
        storage.put(homework.getLessonId(), homework);
        return homework;
    }

    public Optional<Homework> findById(Integer lessonId) {
        return Optional.ofNullable(storage.get(lessonId));
    }

    public List<Homework> findAll() {
        return new ArrayList<>(storage.values());
    }

    public void deleteById(Integer lessonId) {
        storage.remove(lessonId);
    }
}