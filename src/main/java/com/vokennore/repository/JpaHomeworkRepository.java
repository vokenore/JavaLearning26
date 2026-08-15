package com.vokennore.repository;

import com.vokennore.entity.Homework;
import org.springframework.stereotype.Repository;

@Repository
public class JpaHomeworkRepository extends AbstractDao<Homework, Long> implements HomeworkRepository {

    public JpaHomeworkRepository() {
        super(Homework.class);
    }
}
