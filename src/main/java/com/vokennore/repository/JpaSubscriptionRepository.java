package com.vokennore.repository;

import com.vokennore.entity.Subscription;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JpaSubscriptionRepository extends AbstractDao<Subscription, Long> implements SubscriptionRepository {

    public JpaSubscriptionRepository() {
        super(Subscription.class);
    }

    @Override
    public Optional<Subscription> findById(Long userId, Long courseId) {
        TypedQuery<Subscription> query = getEntityManager().createQuery(
                "SELECT s FROM Subscription s WHERE s.student.id = :userId AND s.course.id = :courseId", Subscription.class);
        query.setParameter("userId", userId);
        query.setParameter("courseId", courseId);
        List<Subscription> results = query.getResultList();
        return results.stream().findFirst();
    }

    @Override
    public List<Subscription> findByStudentOrMentorId(Long userId) {
        return getEntityManager().createQuery(
                        "SELECT s FROM Subscription s WHERE s.student.id = :userId OR s.mentor.id = :userId", Subscription.class)
                .setParameter("userId", userId)
                .getResultList();
    }

    @Override
    public void deleteById(Long userId, Long courseId) {
        findById(userId, courseId).ifPresent(this::delete);
    }
}
