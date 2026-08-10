package com.vokennore.repository;

import com.vokennore.dao.AbstractDao;
import com.vokennore.entity.Lesson;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JpaLessonRepository extends AbstractDao<Lesson, Long> implements LessonRepository {

    public JpaLessonRepository() {
        super(Lesson.class);
    }

    @Override
    public List<Lesson> findByCourseId(Long courseId) {
        TypedQuery<Lesson> query = getEntityManager().createQuery(
                "SELECT l FROM Lesson l WHERE l.course.courseId = :courseId", Lesson.class);
        query.setParameter("courseId", courseId);
        return query.getResultList();
    }

    @Override
    public Optional<Lesson> findByIdWithTasks(Long lessonId) {
        TypedQuery<Lesson> query = getEntityManager().createQuery(
                "SELECT DISTINCT l FROM Lesson l LEFT JOIN FETCH l.tasks WHERE l.lessonId = :lessonId", Lesson.class);
        query.setParameter("lessonId", lessonId);
        return query.getResultStream().findFirst();
    }
}
