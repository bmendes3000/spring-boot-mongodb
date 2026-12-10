package org.br.spring.mongo.adapters.out.persistence;

import java.util.List;
import java.util.Optional;

import org.br.spring.mongo.domain.model.User;
import org.br.spring.mongo.domain.ports.out.UserRepositoryPort;

/**
 * Output adapter: implements the {@link UserRepositoryPort} with MongoDB.
 * It is the only class in the domain's neighbourhood that knows about
 * Spring Data.
 */
public class UserRepositoryAdapter implements UserRepositoryPort {

    private final UserMongoRepository repository;

    public UserRepositoryAdapter(UserMongoRepository repository) {
        this.repository = repository;
    }

    @Override
    public User save(User user) {
        return UserPersistenceMapper.toDomain(repository.save(UserPersistenceMapper.toEntity(user)));
    }

    @Override
    public Optional<User> findById(String id) {
        return repository.findById(id).map(UserPersistenceMapper::toDomain);
    }

    @Override
    public List<User> findByName(String name) {
        return repository.findByName(name).stream().map(UserPersistenceMapper::toDomain).toList();
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return repository.findByEmail(email).map(UserPersistenceMapper::toDomain);
    }

    @Override
    public List<User> findAll() {
        return repository.findAll().stream().map(UserPersistenceMapper::toDomain).toList();
    }

    @Override
    public void update(User user) {
        repository.save(UserPersistenceMapper.toEntity(user));
    }

    @Override
    public void deleteById(String id) {
        repository.deleteById(id);
    }
}
