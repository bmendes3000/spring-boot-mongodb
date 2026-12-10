package org.br.spring.mongo.adapters.out.persistence;

import org.br.spring.mongo.domain.model.User;

/**
 * Translates between the domain model and the MongoDB document.
 */
public final class UserPersistenceMapper {

    private UserPersistenceMapper() {
    }

    /**
     * Converts a domain user into its MongoDB document.
     *
     * @param user the domain user
     * @return the document
     */
    public static UserMongoEntity toEntity(User user) {
        return new UserMongoEntity(user.getId(), user.getName(), user.getEmail(), user.getPhone());
    }

    /**
     * Converts a MongoDB document into a domain user.
     *
     * @param entity the document
     * @return the domain user
     */
    public static User toDomain(UserMongoEntity entity) {
        return new User(entity.getId(), entity.getName(), entity.getEmail(), entity.getPhone());
    }
}
