package com.vokennore.repository;

import com.vokennore.entity.Task;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryTaskRepository implements TaskRepository {

    private final Map<Long, Task> storage = new HashMap<>();
    private long idCounter = 0;

    @Override
    public Task save(Task task) {
        if (task.getTaskId() == null) {
            idCounter++;
            task.setTaskId(idCounter);
        }
        storage.put(task.getTaskId(), task);
        return task;
    }

    @Override
    public Optional<Task> findById(Long taskId) {
        return Optional.ofNullable(storage.get(taskId));
    }

    @Override
    public List<Task> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void deleteById(Long taskId) {
        storage.remove(taskId);
    }
}
