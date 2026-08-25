package com.vokennore.repository;

import com.vokennore.entity.Role;
import com.vokennore.entity.User;
import jakarta.persistence.EntityGraph;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.springframework.stereotype.Repository;

import java.util.List;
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
        TypedQuery<User> query = getEntityManager().createQuery(
                "SELECT u FROM User u WHERE u.id = :userId", User.class);
        query.setParameter("userId", userId);
        query.setHint("jakarta.persistence.fetchgraph", entityGraph);
        List<User> results = query.getResultList();
        return results.stream().findFirst();
    }

    @Override
    public Optional<User> findByEmail(String email) {
        TypedQuery<User> query = getEntityManager().createQuery(
                "SELECT u FROM User u WHERE u.email = :email", User.class);
        query.setParameter("email", email);
        List<User> results = query.getResultList();
        return results.stream().findFirst();
    }
}
