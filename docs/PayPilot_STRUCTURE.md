# PayPilot Backend Structure

PayPilot now uses a simple modular Spring Boot structure. Each business module owns its controller, service, domain model, persistence, mapping, and technical adapters. Shared framework setup lives under `common`.

This is intentionally simpler than the earlier `application/domain/infrastructure/presentation` layout. That full hexagonal naming is useful for large systems, but it was making this project harder to navigate than necessary.

## Current Package Tree

```text
com.paypilot.backend
├── BackendApplication.java
├── common
│   ├── config
│   ├── constant
│   ├── exception
│   └── response
├── auth
│   ├── controller
│   ├── dto
│   ├── domain
│   ├── exception
│   ├── mapper
│   ├── persistence
│   ├── port
│   ├── security
│   └── service
└── user
    ├── controller
    ├── dto
    ├── domain
    │   └── service
    ├── exception
    ├── mapper
    ├── messaging
    ├── persistence
    ├── port
    ├── readmodel
    └── service
```

## `common`

Shared cross-module code goes here.

Belongs here:

- `common/config`: Spring Security, Swagger/OpenAPI, global framework configuration.
- `common/constant`: constants reused across modules.
- `common/exception`: global exception handling.
- `common/response`: common API response wrappers.

Does not belong here:

- Business logic.
- Entity-specific repositories.
- Kafka consumers/producers for a specific module.
- Module-specific DTOs.

Why: `SecurityConfig`, `OpenApiConfig`, and response wrappers are not owned by `auth` or `user`; they affect the whole application.

## `auth`

Owns registration, login, password hashing, JWT issuing, and auth account persistence.

Belongs here:

- `controller`: REST endpoints such as `/api/v1/auth/register` and `/api/v1/auth/login`.
- `dto`: request and response records such as `RegisterRequest`, `LoginRequest`, and `AuthTokenResponse`.
- `domain`: auth business model such as `AuthAccount`.
- `exception`: auth-specific exceptions.
- `service`: use-case services such as `RegisterService` and `LoginService`.
- `port`: small interfaces used by services to avoid depending directly on implementation details.
- `persistence`: JPA entity, Spring Data repository, and persistence adapter.
- `security`: BCrypt and JWT adapter implementations.
- `mapper`: MapStruct persistence mapping.

Does not belong here:

- User profile creation logic.
- User MongoDB read-model projection.
- Kafka user events.

Why: auth is about identity and token creation. User profile/read-model work belongs to the `user` module.

## `user`

Owns user creation, user querying, PostgreSQL writes, MongoDB read model, and Kafka user-created projection.

Belongs here:

- `controller`: REST endpoints such as `/api/v1/users`.
- `dto`: API request/response records such as `CreateUserRequest`, `CreateUserResponse`, and `UserResponse`.
- `domain`: user business model such as `User`.
- `domain/service`: small domain-scoped services when a business rule needs to stay close to the model.
- `exception`: user-specific exceptions.
- `service`: use-case services such as `CreateUserService`, `GetUserByIdService`, and `GetAllUsersService`.
- `port`: small interfaces for write, read, and event publishing.
- `persistence`: PostgreSQL/JPA write model.
- `readmodel`: MongoDB read model.
- `messaging`: Kafka event, producer, consumer, and Kafka config.
- `mapper`: MapStruct mappers.

Does not belong here:

- Password hashing.
- JWT issuing.
- Global security configuration.

Why: this module owns user state and user projections. It should not own authentication mechanics.

## Why The Application Layer Was Removed

The old structure had:

- `application/service`
- `domain/service`
- `infrastructure`
- `presentation`
- `bootstrap`

That structure is valid in a strict hexagonal architecture, but here it became too much ceremony. Some classes only passed calls to another class, and `ApplicationServiceBootstrap` existed mainly because services were not Spring beans.

The simplified structure keeps the important separation:

- Controllers stay thin.
- Services own use cases.
- Domain models own business invariants.
- Persistence/messaging/security are technical adapters.
- Common config stays common.

## What Was Removed

Removed because it added noise without enough value:

- `backend/bootstrap`
- `auth/application`
- `auth/domain/service`
- `auth/infrastructure`
- `auth/presentation`
- `user/application`
- `user/domain/service`
- `user/infrastructure`
- `user/presentation`
- Empty placeholder modules: `expense`, `group`, `settlement`
- Query wrapper records: `GetAllUsersQuery`, `GetUserByIdQuery`

## What Is Still Required

Keep these because they have clear jobs:

- `controller`: receives HTTP requests.
- `service`: coordinates business use cases and transactions.
- `domain`: keeps the business model clean.
- `port`: keeps services independent from concrete persistence/messaging/security implementations.
- `persistence`: PostgreSQL/JPA implementation.
- `readmodel`: MongoDB query model.
- `messaging`: Kafka integration.
- `security`: auth-specific BCrypt/JWT implementation.
- `common/config`: app-wide Spring configuration.

## Running With Kafka

Kafka is disabled by default so the API can start even when the local broker is not running.

Run without Kafka:

```bash
./mvnw spring-boot:run
```

Run with Kafka enabled:

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=kafka
```

The Kafka profile uses:

```properties
spring.kafka.bootstrap-servers=localhost:9092
spring.kafka.consumer.properties.spring.json.trusted.packages=com.paypilot.backend.user.messaging
spring.kafka.consumer.properties.spring.json.value.default.type=com.paypilot.backend.user.messaging.UserCreatedEvent
```

Use `KAFKA_BOOTSTRAP_SERVERS` only when the app is not running directly on the host machine.

## Dependency Direction

Preferred direction:

- `controller` -> `service`
- `service` -> `domain` and `port`
- `persistence/readmodel/messaging/security` -> `port` and `domain`
- `common` -> shared framework support only

Avoid:

- Controller directly calling repositories.
- Domain depending on Spring, JPA, MongoDB, Kafka, or HTTP.
- Putting module-specific code into `common`.
- Creating placeholder modules before they have real code.
