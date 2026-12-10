package org.br.spring.mongo.domain.model;

import java.util.Objects;

/**
 * Pure domain model for a user.
 *
 * <p>This class has no framework annotations: no Spring, no MongoDB and no
 * web dependency may appear here. Persistence and transport concerns live
 * in the adapters.</p>
 *
 * <p>The password sent by clients is intentionally absent: it is accepted
 * for backwards compatibility, but it is never persisted and never
 * returned in any response.</p>
 */
public class User {

    private String id;
    private String name;
    private String email;
    private String phone;

    public User() {
    }

    public User(String id, String name, String email, String phone) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof User user)) {
            return false;
        }
        return Objects.equals(id, user.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "User{id='" + id + "', name='" + name + "', email='" + email + "'}";
    }
}
