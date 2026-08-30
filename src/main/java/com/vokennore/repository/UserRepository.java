package com.vokennore.repository;

import com.vokennore.entity.Role;
import com.vokennore.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository {

    User save(User user);

    User update(User user);

    Optional<User> findById(Long userId);

    User getReference(Long userId);

    List<User> findAll();

    void deleteById(Long userId);

    List<User> findByRole(Role role);

    Optional<User> findByIdWithSubscriptions(Long userId);

    Optional<User> findByEmail(String email);
}
