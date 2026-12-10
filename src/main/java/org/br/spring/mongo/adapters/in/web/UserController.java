package org.br.spring.mongo.adapters.in.web;

import java.util.List;

import org.br.spring.mongo.adapters.in.web.dto.UserRequest;
import org.br.spring.mongo.adapters.in.web.dto.UserResponse;
import org.br.spring.mongo.adapters.in.web.mapper.UserWebMapper;
import org.br.spring.mongo.domain.model.User;
import org.br.spring.mongo.domain.ports.in.UserUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

/**
 * REST adapter for users. It only talks to the {@link UserUseCase} input
 * port: it knows HTTP and JSON, but nothing about MongoDB.
 */
@RestController
@RequestMapping("/mongo/user")
public class UserController {

    private final UserUseCase userUseCase;

    public UserController(UserUseCase userUseCase) {
        this.userUseCase = userUseCase;
    }

    /**
     * Creates a new user.
     *
     * @param request the user data
     * @return 201 with the created user
     */
    @PostMapping
    public ResponseEntity<UserResponse> create(@Valid @RequestBody UserRequest request) {
        User created = userUseCase.save(UserWebMapper.toDomain(request));
        return ResponseEntity.status(HttpStatus.CREATED).body(UserWebMapper.toResponse(created));
    }

    /**
     * Lists all users.
     *
     * @return every user
     */
    @GetMapping
    public List<UserResponse> findAll() {
        return userUseCase.findAll().stream().map(UserWebMapper::toResponse).toList();
    }

    /**
     * Finds a user by id.
     *
     * @param id the user id
     * @return 200 with the user, or 404 when it does not exist
     */
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> findById(@PathVariable String id) {
        return userUseCase.findById(id)
                .map(user -> ResponseEntity.ok(UserWebMapper.toResponse(user)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Updates a user.
     *
     * @param id the user id
     * @param request the new user data
     * @return 200 with the updated user
     */
    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> update(@PathVariable String id, @Valid @RequestBody UserRequest request) {
        User updated = UserWebMapper.toDomain(id, request);
        userUseCase.update(updated);
        return ResponseEntity.ok(UserWebMapper.toResponse(updated));
    }

    /**
     * Removes a user.
     *
     * @param id the user id
     * @return 204, whether the user existed or not
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remove(@PathVariable String id) {
        userUseCase.remove(id);
        return ResponseEntity.noContent().build();
    }
}
