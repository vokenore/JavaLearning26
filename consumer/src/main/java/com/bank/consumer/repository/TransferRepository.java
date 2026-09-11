package com.bank.consumer.repository;

import com.bank.consumer.entity.Transfer;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public class TransferRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public Transfer save(Transfer transfer) {
        entityManager.persist(transfer);
        return transfer;
    }

    public boolean existsById(UUID id) {
        return entityManager.find(Transfer.class, id) != null;
    }
}
