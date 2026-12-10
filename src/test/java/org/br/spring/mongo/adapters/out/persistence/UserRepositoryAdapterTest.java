package org.br.spring.mongo.adapters.out.persistence;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Optional;

import org.br.spring.mongo.domain.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * Integration tests for the persistence adapter, running against a real
 * MongoDB (see the {@code test} profile).
 */
@SpringBootTest
@ActiveProfiles("test")
class UserRepositoryAdapterTest {

    @Autowired
    private UserMongoRepository mongoRepository;

    private UserRepositoryAdapter adapter;

    @BeforeEach
    void setUp() {
        adapter = new UserRepositoryAdapter(mongoRepository);
        mongoRepository.deleteAll();
    }

    @Test
    void saveAndFindByIdRoundTrip() {
        User saved = adapter.save(new User(null, "Grace Hopper", "grace@test.com", "+55 11 98888-8888"));

        assertThat(saved.getId()).isNotBlank();

        Optional<User> found = adapter.findById(saved.getId());
        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("Grace Hopper");
        assertThat(found.get().getEmail()).isEqualTo("grace@test.com");
    }

    @Test
    void findByEmailReturnsUser() {
        adapter.save(new User(null, "Alan Turing", "alan@test.com", null));

        Optional<User> found = adapter.findByEmail("alan@test.com");

        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("Alan Turing");
    }

    @Test
    void findByNameSearchesByText() {
        adapter.save(new User(null, "Edsger Dijkstra", "edsger@test.com", null));

        List<User> found = adapter.findByName("Dijkstra");

        assertThat(found).hasSize(1);
        assertThat(found.get(0).getEmail()).isEqualTo("edsger@test.com");
    }

    @Test
    void deleteByIdRemovesUser() {
        User saved = adapter.save(new User(null, "Linus Torvalds", "linus@test.com", null));

        adapter.deleteById(saved.getId());

        assertThat(adapter.findById(saved.getId())).isEmpty();
    }
}
