package com.bank.producer.repository;

import com.bank.producer.entity.Account;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AccountRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public long count() {
        return entityManager.createQuery("SELECT COUNT(a) FROM Account a", Long.class)
                .getSingleResult();
    }

    public Account save(Account account) {
        entityManager.persist(account);
        return account;
    }

    public List<Account> findAll() {
        return entityManager.createQuery("SELECT a FROM Account a", Account.class)
                .getResultList();
    }
}
