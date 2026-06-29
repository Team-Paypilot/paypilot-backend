# PayPilot Backend Structure

PayPilot uses a single-module Spring Boot structure with clear feature packages. Each feature keeps its own business logic and technical code together, while `common` contains only cross-cutting application support.

The structure avoids abstract directional package names. Folder names should be easy to understand from the code alone.

## Package Tree

```text
com.paypilot.backend
├── BackendApplication.java
├── common
│   ├── config
│   ├── constant
│   ├── exception
│   └── response
├── auth
│   ├── domain
│   │   ├── model
│   │   └── exception
│   ├── application
│   │   ├── command
│   │   └── port
│   └── infrastructure
│       ├── controller
│       ├── dto
│       ├── persistence
│       │   └── jpa
│       └── security
└── user
    ├── domain
    │   ├── model
    │   ├── service
    │   └── exception
    ├── application
    │   ├── config
    │   ├── command
    │   ├── query
    │   ├── mapper
    │   └── port
    └── infrastructure
        ├── controller
        ├── dto
        ├── persistence
        │   ├── jpa
        │   ├── mongo
        │   └── mapper
        └── messaging
            └── kafka
```

## Folder Usage

### `common`

Shared framework and API support used by multiple features.

- `common/config`: application-wide Spring configuration such as security and OpenAPI.
- `common/constant`: constants shared across modules.
- `common/exception`: global exception handling.
- `common/response`: common API response wrappers.

Do not put feature-specific business logic, repositories, DTOs, or Kafka code here.

### `domain`

Business model and business rules for a feature.

- `domain/model`: core business objects such as `User` and `AuthAccount`.
- `domain/service`: domain-specific business services when logic does not fit naturally inside one model.
- `domain/exception`: feature-specific business exceptions.

Domain code should stay clean. It should not depend on Spring MVC, JPA, MongoDB, Kafka, controllers, or DTOs.

### `application`

Use cases and application-facing contracts.

- `application/command`: write-side use cases and command/result records, for example create user or register account.
- `application/query`: read-side use cases and query result records.
- `application/port`: interfaces needed by use cases, such as persistence, token, password, and event publishing contracts.
- `application/mapper`: mapping needed by the application layer.
- `application/config`: Spring bean registration for application/domain services when a plain class needs to be wired.

Application code may use domain objects and ports. It should not import controllers, HTTP request DTOs, JPA entities, Mongo documents, Kafka events, or security implementation classes.

### `infrastructure`

Technical implementation code for a feature.

- `infrastructure/controller`: REST controllers. These receive HTTP requests and call application use cases.
- `infrastructure/dto`: API request and response records used by controllers and Swagger/OpenAPI.
- `infrastructure/persistence/jpa`: PostgreSQL write-model entities, repositories, and implementations.
- `infrastructure/persistence/mongo`: MongoDB read-model documents, repositories, and query implementations.
- `infrastructure/persistence/mapper`: mapping between domain models and persistence models.
- `infrastructure/messaging/kafka`: Kafka events, producers, consumers, and Kafka configuration.
- `infrastructure/security`: BCrypt and JWT implementation classes for authentication.

Infrastructure code is allowed to depend on Spring, JPA, MongoDB, Kafka, and security libraries. It implements or uses application ports to connect technical details to business use cases.

## Feature Ownership

### `auth`

Owns registration, login, password hashing, JWT creation, and auth account persistence.

Examples:

- `auth/domain/model/AuthAccount.java`
- `auth/application/command/RegisterService.java`
- `auth/application/port/JwtTokenPort.java`
- `auth/infrastructure/controller/AuthController.java`
- `auth/infrastructure/security/JwtTokenAdapter.java`

Do not put user profile projection or user-created Kafka handling in `auth`.

### `user`

Owns user creation, user queries, PostgreSQL user writes, MongoDB user read model, and Kafka user-created projection.

Examples:

- `user/domain/model/User.java`
- `user/application/command/CreateUserService.java`
- `user/application/query/GetUserByIdService.java`
- `user/application/port/UserReadPort.java`
- `user/infrastructure/controller/UserController.java`
- `user/infrastructure/messaging/kafka/UserKafkaProducer.java`

Do not put password hashing, JWT issuing, or auth-account persistence in `user`.

## Dependency Direction

Preferred direction:

```text
controller/dto -> application -> domain
infrastructure persistence/messaging/security -> application port -> domain
common -> shared support only
```

Avoid:

- Controllers directly calling repositories.
- Application services importing controller DTOs.
- Domain classes importing Spring, JPA, MongoDB, Kafka, or HTTP classes.
- Feature-specific code in `common`.
- Creating empty feature packages before they contain real code.

## Kafka Package Names

Kafka event classes live in:

```text
com.paypilot.backend.user.infrastructure.messaging.kafka
```

Kafka JSON properties must match that package:

```properties
spring.kafka.consumer.properties.spring.json.trusted.packages=com.paypilot.backend.user.infrastructure.messaging.kafka
spring.kafka.consumer.properties.spring.json.value.default.type=com.paypilot.backend.user.infrastructure.messaging.kafka.UserCreatedEvent
```

## Maven Module Decision

Keep this as a single Maven module for now. The package structure gives the project clean boundaries without adding multi-module build complexity.

Consider multi-module Maven later only when features become large, separate teams own different modules, or shared libraries need to be reused by other deployable applications.
