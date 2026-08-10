package com.vokennore.repository;

import com.vokennore.entity.Homework;

import java.util.List;
import java.util.Optional;

public interface HomeworkRepository {

    Homework save(Homework homework);

    Homework update(Homework homework);

    Optional<Homework> findById(Long lessonId);

    List<Homework> findAll();

    void deleteById(Long lessonId);
}
