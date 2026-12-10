package org.br.spring.mongo.adapters.out.persistence;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

/**
 * Spring Data repository for users. The {@code findById}, {@code findAll},
 * {@code save} and {@code deleteById} operations are inherited from
 * {@link MongoRepository}; only the custom queries are declared here.
 */
@Repository
public interface UserMongoRepository extends MongoRepository<UserMongoEntity, String> {

    /**
     * Finds users by name, using a MongoDB text search. Requires the text
     * index declared on the {@code name} field of {@link UserMongoEntity}.
     *
     * @param name the name (or part of it) to search for
     * @return the matching documents
     */
    @Query("{ name: { $text: { $search: ?0 } } }")
    List<UserMongoEntity> findByName(String name);

    /**
     * Finds a user by email.
     *
     * @param email the user email
     * @return the document, or empty when it does not exist
     */
    @Query("{ email: ?0 }")
    Optional<UserMongoEntity> findByEmail(String email);
}
