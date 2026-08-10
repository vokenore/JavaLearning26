package com.vokennore.repository;

import com.vokennore.entity.Task;

import java.util.List;
import java.util.Optional;

public interface TaskRepository {

    Task save(Task task);

    Task update(Task task);

    Optional<Task> findById(Long taskId);

    Task getReference(Long taskId);

    List<Task> findAll();

    void deleteById(Long taskId);
}
