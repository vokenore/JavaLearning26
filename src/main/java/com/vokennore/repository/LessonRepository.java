package com.vokennore.repository;

import com.vokennore.entity.Lesson;

import java.util.List;
import java.util.Optional;

public interface LessonRepository {

    Lesson save(Lesson lesson);

    Optional<Lesson> findById(Long lessonId);

    List<Lesson> findAll();

    void deleteById(Long lessonId);
}
