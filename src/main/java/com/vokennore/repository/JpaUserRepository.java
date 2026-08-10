package com.vokennore.repository;

import com.vokennore.dao.AbstractDao;
import com.vokennore.entity.Role;
import com.vokennore.entity.User;
import jakarta.persistence.EntityGraph;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class JpaUserRepository extends AbstractDao<User, Long> implements UserRepository {

    public JpaUserRepository() {
        super(User.class);
    }

    @Override
    public List<User> findByRole(Role role) {
        CriteriaBuilder criteriaBuilder = getEntityManager().getCriteriaBuilder();
        CriteriaQuery<User> criteriaQuery = criteriaBuilder.createQuery(User.class);
        Root<User> root = criteriaQuery.from(User.class);
        criteriaQuery.where(criteriaBuilder.equal(root.get("role"), role));
        return getEntityManager().createQuery(criteriaQuery).getResultList();
    }

    @Override
    public Optional<User> findByIdWithSubscriptions(Long userId) {
        EntityGraph<?> entityGraph = getEntityManager().getEntityGraph("User.subscriptionsAsStudent");
        Map<String, Object> hints = new HashMap<>();
        hints.put("jakarta.persistence.fetchgraph", entityGraph);
        User user = getEntityManager().find(User.class, userId, hints);
        return Optional.ofNullable(user);
    }
}
