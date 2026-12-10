package org.br.spring.mongo.domain.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.br.spring.mongo.domain.model.User;
import org.br.spring.mongo.domain.ports.out.UserRepositoryPort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

/**
 * Unit tests for the domain service. The repository port is mocked, so
 * these tests run without a database, a web server or Spring.
 */
@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepositoryPort repository;

    @InjectMocks
    private UserService service;

    @Test
    void saveDelegatesToPort() {
        User user = new User(null, "Ada", "ada@test.com", "999");
        when(repository.save(user)).thenReturn(new User("1", "Ada", "ada@test.com", "999"));

        User saved = service.save(user);

        assertThat(saved.getId()).isEqualTo("1");
        verify(repository).save(user);
    }

    @Test
    void findByIdReturnsEmptyWhenMissing() {
        when(repository.findById("missing")).thenReturn(Optional.empty());

        assertThat(service.findById("missing")).isEmpty();
    }

    @Test
    void findAllDelegatesToPort() {
        when(repository.findAll()).thenReturn(List.of(new User("1", "Ada", "ada@test.com", "999")));

        assertThat(service.findAll()).hasSize(1);
    }

    @Test
    void removeDelegatesDeleteById() {
        service.remove("1");

        verify(repository).deleteById("1");
    }
}
