package org.br.spring.mongo.domain.ports.in;

import java.util.List;
import java.util.Optional;

import org.br.spring.mongo.domain.model.User;

/**
 * Input port: the use cases the application offers for users.
 * The web adapter depends only on this port, never on the service
 * implementation.
 */
public interface UserUseCase {

    /**
     * Saves a new user.
     *
     * @param user the user to save
     * @return the saved user, with its generated id
     */
    User save(User user);

    /**
     * Finds a user by id.
     *
     * @param id the user id
     * @return the user, or empty when it does not exist
     */
    Optional<User> findById(String id);

    /**
     * Finds users by name, using a text search.
     *
     * @param name the name (or part of it) to search for
     * @return the matching users
     */
    List<User> findByName(String name);

    /**
     * Finds a user by email.
     *
     * @param email the user email
     * @return the user, or empty when it does not exist
     */
    Optional<User> findByEmail(String email);

    /**
     * Lists all users.
     *
     * @return every user
     */
    List<User> findAll();

    /**
     * Updates a user. The user must carry its id.
     *
     * @param user the user with the new data
     */
    void update(User user);

    /**
     * Removes a user by id. Removing a user that does not exist is a no-op.
     *
     * @param id the user id
     */
    void remove(String id);
}
