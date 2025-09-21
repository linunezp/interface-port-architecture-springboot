## Arquitectura y Diagramas del Proyecto

Este documento describe la arquitectura basada en puertos y adaptadores (Hexagonal) del proyecto, sus clases principales y los flujos de creación y consulta de usuarios.

### Vista de arquitectura (capas y adaptadores)

```mermaid
flowchart LR
    subgraph Infra[Infrastructure]
        subgraph Web[Controller]
            UC[UserController]
        end
        subgraph Persistence[Persistence Adapter]
            JPA[JpaUserRepositoryAdapter]
            SDR[(SpringDataUserRepository\nJpaRepository<UserEntity,Long>)]
            DB[(Database)]
        end
    end

    subgraph App[Application]
        USvc[UserService Use Cases]
        portOut[[UserRepositoryPort]]
        portIn1[[CreateUserUseCase]]
        portIn2[[GetUserUseCase]]
    end

    subgraph Domain[Domain]
        UModel[(User)]
        Valid[UserValidationService]
    end

    UC -->|invoca| portIn1
    UC -->|invoca| portIn2
    portIn1 -.implementa .-> USvc
    portIn2 -.implementa .-> USvc
    USvc -->|usa| Valid
    USvc -->|depende de| portOut
    portOut -.implementa .-> JPA
    JPA -->|usa| SDR
    SDR --> DB
    USvc -->|transfiere| UModel
    UC -->|mapea DTOs| UModel
```

Notas:
- `UserService` implementa los puertos de entrada (Create/Get) y depende del puerto de salida `UserRepositoryPort`.
- `JpaUserRepositoryAdapter` implementa el puerto de salida y delega en `SpringDataUserRepository` (Spring Data JPA) para persistencia.
- `UserController` expone endpoints REST y mapea entre DTOs (`UserRequest`/`UserResponse`) y el modelo de dominio `User`.

### Diagrama de clases (principales)

```mermaid
classDiagram
    direction LR

    class User {
        +Long id
        +String name
        +String lastName
    }

    class UserEntity {
        -Long id
        -String name
        -String lastName
        +getId() Long
        +setId(Long)
        +getName() String
        +setName(String)
        +getLastName() String
        +setLastName(String)
    }

    class UserRequest {
        +String name
        +String lastName
    }

    class UserResponse {
        +Long id
        +String name
        +String lastName
    }

    class CreateUserUseCase {
        <<interface>>
        +createUser(User) User
    }

    class GetUserUseCase {
        <<interface>>
        +findById(Long) Optional~User~
    }

    class UserRepositoryPort {
        <<interface>>
        +save(User) User
        +findById(Long) Optional~User~
    }

    class UserService {
        +createUser(User) User
        +findById(Long) Optional~User~
        -userRepositoryPort: UserRepositoryPort
    }

    class JpaUserRepositoryAdapter {
        +save(User) User
        +findById(Long) Optional~User~
        -jpaUserRepository: SpringDataUserRepository
        -userPersistenceMapper: UserPersistenceMapper
    }

    class SpringDataUserRepository {
        <<interface>>
        <<JpaRepository<UserEntity, Long>>
    }

    class UserController {
        +createUser(UserRequest) UserResponse
        +getUserById(Long) UserResponse
        -createUserUseCase: CreateUserUseCase
        -getUserUseCase: GetUserUseCase
        -userMapper: UserMapper
    }
    class UserMapper {
        <<MapStruct>>
        +toDomain(UserRequest) User
        +toResponse(User) UserResponse
    }

    class UserPersistenceMapper {
        <<MapStruct>>
        +toEntity(User) UserEntity
        +toDomain(UserEntity) User
    }

    class UserValidationService {
        +isValid(User) boolean
    }

    UserService ..|> CreateUserUseCase
    UserService ..|> GetUserUseCase
    JpaUserRepositoryAdapter ..|> UserRepositoryPort
    JpaUserRepositoryAdapter --> SpringDataUserRepository

    UserController ..> CreateUserUseCase : usa
    UserController ..> GetUserUseCase : usa
    UserService ..> UserRepositoryPort : depende
    UserService ..> UserValidationService : usa

    SpringDataUserRepository ..> UserEntity
    JpaUserRepositoryAdapter ..> UserEntity : usa mapper
    JpaUserRepositoryAdapter ..> User : usa mapper
    UserController ..> UserRequest : consume
    UserController ..> UserResponse : produce
    UserController ..> UserMapper : usa
    JpaUserRepositoryAdapter ..> UserPersistenceMapper : usa
```

### Secuencia: crear usuario

```mermaid
sequenceDiagram
    autonumber
    actor C as Cliente
    participant UC as UserController
    participant S as UserService
    participant V as UserValidationService
    participant P as UserRepositoryPort
    participant A as JpaUserRepositoryAdapter
    participant R as SpringDataUserRepository
    participant DB as Database

    C->>UC: POST /users/path\nUserRequest{name,lastName}
    UC->>UC: mapear a User (UserMapper)
    UC->>S: createUser(User)
    S->>V: isValid(User)
    V-->>S: boolean
    alt válido
        S->>P: save(User)
        P->>A: save(User)
    A->>A: mapear a UserEntity (UserPersistenceMapper)
        A->>R: save(UserEntity)
        R->>DB: INSERT
        DB-->>R: UserEntity persistido
        R-->>A: UserEntity
        A-->>S: User
    else inválido
        S-->>UC: IllegalArgumentException
    end
    S-->>UC: User
    UC->>UC: mapear a UserResponse (UserMapper)
    UC-->>C: 201 Created + UserResponse
```

### Secuencia: obtener usuario por id

```mermaid
sequenceDiagram
    autonumber
    actor C as Cliente
    participant UC as UserController
    participant S as UserService
    participant P as UserRepositoryPort
    participant A as JpaUserRepositoryAdapter
    participant R as SpringDataUserRepository
    participant DB as Database

    C->>UC: GET /users/{id}
    UC->>S: findById(id)
    S->>P: findById(id)
    P->>A: findById(id)
    A->>R: findById(id)
    R->>DB: SELECT by id
    DB-->>R: UserEntity?
    R-->>A: Optional<UserEntity>
    A-->>S: Optional<User>
    alt encontrado
        S-->>UC: Optional.of(User)
    UC->>UC: mapear a UserResponse (UserMapper)
        UC-->>C: 200 OK + UserResponse
    else no encontrado
        S-->>UC: Optional.empty()
        UC-->>C: 404 Not Found
    end
```

### Endpoints expuestos (referencia rápida)

- POST `/users/path` crea un usuario con `UserRequest{name,lastName}` y retorna `UserResponse`.
- GET `/users/{id}` devuelve `UserResponse` del usuario encontrado.

Consideraciones:
- El método GET en `UserController` debería anotar el `id` con `@PathVariable Long id` para enlazar correctamente el path parameter.
- Puedes ajustar `@PostMapping("path")` a `@PostMapping` si deseas que sea `POST /users` directamente.
