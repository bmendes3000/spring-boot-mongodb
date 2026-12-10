package org.br.spring.mongo.adapters.in.web.mapper;

import org.br.spring.mongo.adapters.in.web.dto.UserRequest;
import org.br.spring.mongo.adapters.in.web.dto.UserResponse;
import org.br.spring.mongo.domain.model.User;

/**
 * Translates between the HTTP layer (DTOs) and the domain model.
 */
public final class UserWebMapper {

    private UserWebMapper() {
    }

    /**
     * Converts a create request into a domain user. The password is
     * deliberately dropped here: it is never persisted nor returned.
     *
     * @param request the request payload
     * @return a domain user without id
     */
    public static User toDomain(UserRequest request) {
        return new User(null, request.name(), request.email(), request.phone());
    }

    /**
     * Converts an update request into a domain user with the given id.
     *
     * @param id the user id from the URL
     * @param request the request payload
     * @return a domain user with the given id
     */
    public static User toDomain(String id, UserRequest request) {
        return new User(id, request.name(), request.email(), request.phone());
    }

    /**
     * Converts a domain user into its response payload.
     *
     * @param user the domain user
     * @return the response payload
     */
    public static UserResponse toResponse(User user) {
        return new UserResponse(user.getId(), user.getName(), user.getEmail(), user.getPhone());
    }
}
