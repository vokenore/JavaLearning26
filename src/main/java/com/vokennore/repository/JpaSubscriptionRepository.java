package com.vokennore.repository;

import com.vokennore.dao.AbstractDao;
import com.vokennore.entity.Subscription;
import com.vokennore.entity.SubscriptionId;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JpaSubscriptionRepository extends AbstractDao<Subscription, SubscriptionId> implements SubscriptionRepository {

    public JpaSubscriptionRepository() {
        super(Subscription.class);
    }

    @Override
    public Optional<Subscription> findById(Long userId, Long courseId) {
        return findById(new SubscriptionId(userId, courseId));
    }

    @Override
    public List<Subscription> findAll() {
        return super.findAll();
    }

    @Override
    public void deleteById(Long userId, Long courseId) {
        deleteById(new SubscriptionId(userId, courseId));
    }
}
