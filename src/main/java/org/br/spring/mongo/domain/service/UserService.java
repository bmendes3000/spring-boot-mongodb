package org.br.spring.mongo.domain.service;

import java.util.List;
import java.util.Optional;

import org.br.spring.mongo.domain.model.User;
import org.br.spring.mongo.domain.ports.in.UserUseCase;
import org.br.spring.mongo.domain.ports.out.UserRepositoryPort;

/**
 * Domain service implementing the user use cases.
 *
 * <p>It depends only on the {@link UserRepositoryPort} output port, so the
 * business rules here can be tested without a database, a web server or
 * any Spring annotation.</p>
 */
public class UserService implements UserUseCase {

    private final UserRepositoryPort repository;

    public UserService(UserRepositoryPort repository) {
        this.repository = repository;
    }

    @Override
    public User save(User user) {
        return repository.save(user);
    }

    @Override
    public Optional<User> findById(String id) {
        return repository.findById(id);
    }

    @Override
    public List<User> findByName(String name) {
        return repository.findByName(name);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return repository.findByEmail(email);
    }

    @Override
    public List<User> findAll() {
        return repository.findAll();
    }

    @Override
    public void update(User user) {
        repository.update(user);
    }

    @Override
    public void remove(String id) {
        repository.deleteById(id);
    }
}
