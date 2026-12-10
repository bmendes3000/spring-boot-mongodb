package org.br.spring.mongo.infrastructure.config;

import org.br.spring.mongo.adapters.out.persistence.UserMongoRepository;
import org.br.spring.mongo.adapters.out.persistence.UserRepositoryAdapter;
import org.br.spring.mongo.domain.ports.in.UserUseCase;
import org.br.spring.mongo.domain.ports.out.UserRepositoryPort;
import org.br.spring.mongo.domain.service.UserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Infrastructure wiring: the only place where Spring beans are assembled
 * by hand. The domain classes and the adapters carry no Spring
 * annotations of their own, so the dependency direction stays explicit
 * here: web -&gt; use case -&gt; repository port -&gt; MongoDB adapter.
 *
 * <p>No {@code MongoConfig} is needed: Spring Boot auto-configuration
 * already provides the MongoDB connection and the Spring Data
 * repositories for this package.</p>
 */
@Configuration
public class BeanConfig {

    @Bean
    public UserRepositoryPort userRepositoryPort(UserMongoRepository mongoRepository) {
        return new UserRepositoryAdapter(mongoRepository);
    }

    @Bean
    public UserUseCase userUseCase(UserRepositoryPort repositoryPort) {
        return new UserService(repositoryPort);
    }
}
