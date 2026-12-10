package org.br.spring.mongo.adapters.out.persistence;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.index.TextIndexed;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * MongoDB document for a user. All persistence annotations live here,
 * in the output adapter, never in the domain model.
 */
@Document(collection = "user")
public class UserMongoEntity {

    @Id
    private String id;

    @TextIndexed
    private String name;

    @Indexed(unique = true)
    private String email;

    private String phone;

    public UserMongoEntity() {
    }

    public UserMongoEntity(String id, String name, String email, String phone) {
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
}
