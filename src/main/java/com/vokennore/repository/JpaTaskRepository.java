package com.vokennore.repository;

import com.vokennore.dao.AbstractDao;
import com.vokennore.entity.Task;
import org.springframework.stereotype.Repository;

@Repository
public class JpaTaskRepository extends AbstractDao<Task, Long> implements TaskRepository {

    public JpaTaskRepository() {
        super(Task.class);
    }
}
