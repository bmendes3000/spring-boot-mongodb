package org.br.spring.mongo.adapters.in.web.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * Payload received when creating or updating a user.
 *
 * <p>The {@code password} is accepted for backwards compatibility with the
 * original API, but it is never persisted and never returned: the mapper
 * drops it before the data reaches the domain.</p>
 */
public record UserRequest(
        @NotBlank(message = "name must not be blank") String name,
        @NotBlank(message = "email must not be blank") @Email(message = "email must be valid") String email,
        String phone,
        String password) {
}
