package org.br.spring.mongo.adapters.in.web.dto;

/**
 * Payload returned for a user. It never contains a password.
 */
public record UserResponse(String id, String name, String email, String phone) {
}
