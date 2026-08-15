package com.vokennore.repository;

import com.vokennore.entity.Course;
import com.vokennore.entity.Difficulty;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Root;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JpaCourseRepository extends AbstractDao<Course, Long> implements CourseRepository {

    public JpaCourseRepository() {
        super(Course.class);
    }

    @Override
    public List<Course> findByDifficulty(Difficulty difficulty) {
        CriteriaBuilder criteriaBuilder = getEntityManager().getCriteriaBuilder();
        CriteriaQuery<Course> criteriaQuery = criteriaBuilder.createQuery(Course.class);
        Root<Course> root = criteriaQuery.from(Course.class);
        criteriaQuery.where(criteriaBuilder.equal(root.get("difficulty"), difficulty));
        return getEntityManager().createQuery(criteriaQuery).getResultList();
    }

    @Override
    public Optional<Course> findByIdWithLessons(Long courseId) {
        CriteriaBuilder criteriaBuilder = getEntityManager().getCriteriaBuilder();
        CriteriaQuery<Course> criteriaQuery = criteriaBuilder.createQuery(Course.class);
        Root<Course> root = criteriaQuery.from(Course.class);
        root.fetch("lessons", JoinType.LEFT);
        criteriaQuery.where(criteriaBuilder.equal(root.get("id"), courseId));
        criteriaQuery.distinct(true);
        List<Course> results = getEntityManager().createQuery(criteriaQuery).getResultList();
        return results.stream().findFirst();
    }
}
