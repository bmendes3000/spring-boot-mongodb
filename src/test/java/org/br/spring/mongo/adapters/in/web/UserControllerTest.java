package org.br.spring.mongo.adapters.in.web;

import static org.assertj.core.api.Assertions.assertThat;

import org.br.spring.mongo.adapters.in.web.dto.UserRequest;
import org.br.spring.mongo.adapters.in.web.dto.UserResponse;
import org.br.spring.mongo.adapters.out.persistence.UserMongoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.client.RestTestClient;

/**
 * End-to-end tests for the user REST API, running against a real server
 * on a random port and a real MongoDB (see the {@code test} profile).
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
@ActiveProfiles("test")
class UserControllerTest {

    @Autowired
    private RestTestClient client;

    @Autowired
    private UserMongoRepository repository;

    @BeforeEach
    void cleanUp() {
        repository.deleteAll();
    }

    private UserResponse createUser(String name, String email) {
        UserResponse created = client.post()
                .uri("/mongo/user")
                .body(new UserRequest(name, email, "+55 11 99999-9999", "secret"))
                .exchange()
                .expectStatus().isCreated()
                .expectBody(UserResponse.class)
                .returnResult()
                .getResponseBody();
        assertThat(created).isNotNull();
        return created;
    }

    @Test
    void createReturnsCreatedUserWithoutPassword() {
        UserResponse created = createUser("Ada Lovelace", "ada@test.com");

        assertThat(created.id()).isNotBlank();
        assertThat(created.name()).isEqualTo("Ada Lovelace");
        assertThat(created.email()).isEqualTo("ada@test.com");
        assertThat(created.phone()).isEqualTo("+55 11 99999-9999");
    }

    @Test
    void findByIdReturnsUserAndMissingIdReturns404() {
        UserResponse created = createUser("Grace Hopper", "grace@test.com");

        UserResponse found = client.get()
                .uri("/mongo/user/" + created.id())
                .exchange()
                .expectStatus().isOk()
                .expectBody(UserResponse.class)
                .returnResult()
                .getResponseBody();

        assertThat(found).isNotNull();
        assertThat(found.email()).isEqualTo("grace@test.com");

        client.get()
                .uri("/mongo/user/does-not-exist")
                .exchange()
                .expectStatus().isNotFound();
    }

    @Test
    void findAllListsCreatedUsers() {
        createUser("Alan Turing", "alan@test.com");
        createUser("Edsger Dijkstra", "edsger@test.com");

        UserResponse[] users = client.get()
                .uri("/mongo/user")
                .exchange()
                .expectStatus().isOk()
                .expectBody(UserResponse[].class)
                .returnResult()
                .getResponseBody();

        assertThat(users).hasSize(2);
    }

    @Test
    void updateChangesUserData() {
        UserResponse created = createUser("John Doe", "john@test.com");

        UserResponse updated = client.put()
                .uri("/mongo/user/" + created.id())
                .body(new UserRequest("John Updated", "john@test.com", "+55 11 98888-8888", null))
                .exchange()
                .expectStatus().isOk()
                .expectBody(UserResponse.class)
                .returnResult()
                .getResponseBody();

        assertThat(updated).isNotNull();
        assertThat(updated.id()).isEqualTo(created.id());
        assertThat(updated.name()).isEqualTo("John Updated");
        assertThat(updated.phone()).isEqualTo("+55 11 98888-8888");
    }

    @Test
    void removeDeletesUser() {
        UserResponse created = createUser("Linus Torvalds", "linus@test.com");

        client.delete()
                .uri("/mongo/user/" + created.id())
                .exchange()
                .expectStatus().isNoContent();

        client.get()
                .uri("/mongo/user/" + created.id())
                .exchange()
                .expectStatus().isNotFound();
    }

    @Test
    void createWithInvalidBodyReturns400() {
        client.post()
                .uri("/mongo/user")
                .body(new UserRequest("", "not-an-email", null, null))
                .exchange()
                .expectStatus().isBadRequest();
    }
}
