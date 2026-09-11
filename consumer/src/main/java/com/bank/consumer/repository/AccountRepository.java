package com.bank.consumer.repository;

import com.bank.consumer.entity.Account;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class AccountRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public Optional<Account> findById(Long id) {
        return Optional.ofNullable(entityManager.find(Account.class, id));
    }

    public Account update(Account account) {
        return entityManager.merge(account);
    }
}
