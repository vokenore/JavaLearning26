package com.vokennore.repository;

import com.vokennore.entity.Task;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class TaskRepository {

    private final Map<Integer, Task> storage = new HashMap<>();
    private final AtomicInteger idGenerator = new AtomicInteger(0);

    public Task save(Task task) {
        if (task.getTaskId() == null) {
            task.setTaskId(idGenerator.incrementAndGet());
        }
        storage.put(task.getTaskId(), task);
        return task;
    }

    public Optional<Task> findById(Integer taskId) {
        return Optional.ofNullable(storage.get(taskId));
    }

    public List<Task> findAll() {
        return new ArrayList<>(storage.values());
    }

    public void deleteById(Integer taskId) {
        storage.remove(taskId);
    }
}