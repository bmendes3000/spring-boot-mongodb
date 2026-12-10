# spring-boot-mongodb

Projeto de exemplo que mostra a integração entre Spring Boot e MongoDB, com uma
API REST simples de usuários.

Este repositório foi modernizado em 2026 como piloto de modernização dos
repositórios antigos do autor: Java 25, Spring Boot 4.2.0 e arquitetura
hexagonal. O objetivo é que ele sirva como base de estudo — dá para copiar
o projeto e usar como ponto de partida para uma API REST com MongoDB.

## Stack

- Java 25 (LTS)
- Spring Boot 4.2.0 (Spring Framework 7.1, Spring Data MongoDB 5.2.0)
- MongoDB 8
- Maven Wrapper (Maven 3.9.11)
- JUnit 5 + AssertJ + Mockito, RestTestClient

## Pré-requisitos

- JDK 25
- Docker, para subir o MongoDB local — ou um MongoDB acessível

## Como rodar

```bash
docker compose up -d
chmod +x mvnw   # só na primeira vez, caso o git não tenha preservado a permissão
./mvnw spring-boot:run
```

A API sobe em `http://localhost:8080`.

Sem Docker, aponte a variável `MONGODB_URI` para o seu MongoDB:

```bash
MONGODB_URI=mongodb://localhost:27017/dblearn ./mvnw spring-boot:run
```

> Nunca commite credenciais reais no `application.properties`. A conexão
> vem da variável de ambiente `MONGODB_URI`, e o valor padrão local não
> usa autenticação.

## Endpoints

| Método | Caminho | Descrição |
| ------ | ------- | --------- |
| `GET` | `/mongo/user` | Lista todos os usuários |
| `GET` | `/mongo/user/{id}` | Busca um usuário (404 se não existir) |
| `POST` | `/mongo/user` | Cria um usuário (201) |
| `PUT` | `/mongo/user/{id}` | Atualiza um usuário (200) |
| `DELETE` | `/mongo/user/{id}` | Remove um usuário (204) |

Exemplos com `curl`:

```bash
# criar
curl -X POST http://localhost:8080/mongo/user \
  -H 'Content-Type: application/json' \
  -d '{"name": "Ada Lovelace", "email": "ada@test.com", "phone": "+55 11 99999-9999"}'

# listar
curl http://localhost:8080/mongo/user

# buscar por id
curl http://localhost:8080/mongo/user/<id>

# atualizar
curl -X PUT http://localhost:8080/mongo/user/<id> \
  -H 'Content-Type: application/json' \
  -d '{"name": "Ada Updated", "email": "ada@test.com", "phone": "+55 11 98888-8888"}'

# remover
curl -X DELETE http://localhost:8080/mongo/user/<id>
```

O campo `password` é aceito no corpo da requisição por compatibilidade
com a API original, mas nunca é persistido nem devolvido nas respostas.

## Como testar

```bash
./mvnw -B verify
```

Os testes usam o perfil `test` (banco `dblearn-test`) e precisam de um
MongoDB em `localhost:27017`. Suba com `docker compose up -d` antes de
rodar localmente. No GitHub Actions o workflow de CI sobe o MongoDB 8
como serviço e roda o mesmo comando.

Os testes são de três tipos:

- `UserControllerTest`: end-to-end da API REST, com servidor real em
  porta aleatória e `RestTestClient`.
- `UserServiceTest`: testes de unidade do serviço de domínio, com o
  repositório mockado — sem banco, sem servidor e sem Spring.
- `UserRepositoryAdapterTest`: testes de integração do adaptador de
  persistência contra um MongoDB real.

## Fluxo de contribuição: push para `feature/*` cria o PR sozinho

1. Crie uma branch `feature/<o-que-vai-mudar>` a partir da `master`.
2. Faça o push. O workflow `.github/workflows/auto-pr.yml` roda o build
   e os testes (`./mvnw -B verify`, JDK 25, MongoDB 8 como serviço).
3. Se tudo passar, um PR é criado automaticamente para a `master` — só
   se ainda não existir um PR para aquela branch.
4. O merge **não** é automático: o PR fica aguardando revisão.

O workflow `.github/workflows/ci.yml` continua cobrindo os builds da
`master` e dos PRs abertos para ela.

## Arquitetura hexagonal

```
src/main/java/org/br/spring/mongo/
├── SpringBootMongodbApplication.java
├── domain/
│   ├── model/User.java                 # modelo puro, sem frameworks
│   ├── ports/in/UserUseCase.java       # casos de uso
│   ├── ports/out/UserRepositoryPort.java
│   └── service/UserService.java        # regras, só conhece a porta out
├── adapters/
│   ├── in/web/
│   │   ├── UserController.java         # REST, só conhece o caso de uso
│   │   ├── dto/UserRequest.java, UserResponse.java
│   │   └── mapper/UserWebMapper.java
│   └── out/persistence/
│       ├── UserMongoEntity.java        # @Document, @Id, índices
│       ├── UserMongoRepository.java    # Spring Data
│       ├── UserPersistenceMapper.java
│       └── UserRepositoryAdapter.java  # implementa a porta out
└── infrastructure/config/BeanConfig.java  # montagem dos beans
```

A regra de dependência é uma só: **o domínio não importa nada de
Spring, MongoDB ou web**. Os adaptadores dependem do domínio, nunca o
contrário, e a infraestrutura é o único lugar com `@Configuration` e
`@Bean`, montando os beans à mão para deixar a direção explícita.

## Como copiar como base de estudo

1. Clone ou faça fork deste repositório.
2. Troque o `groupId`/`artifactId` no `pom.xml` e o nome do projeto.
3. Renomeie o pacote `org.br.spring.mongo` para o seu.
4. Adapte o modelo `User` e os adaptadores para a sua entidade.
5. Rode `./mvnw -B verify` e ajuste até ficar verde.

## Licença

MIT — veja o arquivo [LICENSE](LICENSE).
