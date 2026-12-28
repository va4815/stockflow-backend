# StockFlow Backend

## Overview

StockFlow is an order and inventory management system that helps small merchants keep stock accurate across `In-Store`, `Online` and `Manual` orders.

The project is under active development. See [Implementation Status](#implementation-status) for what is available today, and the [StockFlow documentation](https://github.com/va4815/stockflow-docs) for the business requirements, architecture and design decisions.

## Related Repositories

StockFlow is split into separate repositories for code, documentation and support resources.

| Repository | Description |
|:---|:---|
| stockflow-backend (this repository) | Core backend application |
| [stockflow-docs](https://github.com/va4815/stockflow-docs) | Functional specifications, system architecture, database design and architecture decision records |
| [stockflow-resources](https://github.com/va4815/stockflow-resources) | Scripts and configuration files for development and deployment |


## Architecture

The diagram shows the target design. See [Implementation Status](#implementation-status) for what is built so far.

```mermaid
flowchart TD
    Client["Client (Web / POS / Admin)"] --> Gateway
    Gateway[API Gateway] --> Backend
    
    subgraph Backend[StockFlow Backend]
        Auth[Authentication Module]
        Product[Product Module]
        Inventory[Inventory Module]
        Order[Order Module]
    end
    
    subgraph Database["Stockflow Database"]
        AuthSchema[Authentication Schema]
        ProductSchema[Product Schema]
        InventorySchema[Inventory Schema]
        OrderSchema[Order Schema]
    end

    Auth -->|Authenticate users| Keycloak[Keycloak]
    Auth --> AuthSchema
    Product --> ProductSchema
    Inventory --> InventorySchema
    Order --> OrderSchema

```

- **Module boundaries:** Each module owns its business logic and database schema. Modules communicate through interfaces and do not access each other's schemas.
- **Independent migrations:** Each schema has its own Flyway migration history, so a module can be extracted together with its data.
- **Authentication and authorisation:** Keycloak verifies credentials and issues tokens. The backend acts as an OAuth 2.0 resource server and manages roles and permissions in its own database.

## Implementation Status

| Area | Status | Scope |
|:---|:---|:---|
| **Foundation** | Done | Per-schema Flyway migrations, global exception handling, trace IDs, API versioning |
| **Authentication** | In progress | Database schema, entities, repositories and user registration |
| **Product** | Planned | - |
| **Inventory** | Planned | - |
| **Order** | Planned | - |

For current tasks and upcoming work, see the [StockFlow Trello board](https://trello.com/b/AVsN5wMG/stockflow).


## Engineering Highlights

### Independent database migrations per module

A single migration history would tie all modules together and make them harder to separate later. Each module has its own migration folder, PostgreSQL schema and Flyway history table, so its database changes can move with it if it is extracted into a microservice.

Code: [`FlywayConfiguration`](src/main/java/com/va4815/stockflow/config/FlywayConfiguration.java)


## Technology Stack

| Category | Technology | Purpose |
|:---|:---|:---|
| Language | Java 21 | Main programming language |
| Framework | Spring Boot 4.1, Spring MVC | REST APIs and application configuration |
| Security | Spring Security | Endpoint protection and access control |
| Identity provider | Keycloak 26 | User authentication and token issuing (integration in progress) |
| Database | PostgreSQL 18 | Data storage, with one schema per module |
| Data access | Spring Data JPA, Hibernate | Entity mapping and repositories |
| Migrations | Flyway | Versioned database changes for each module |
| Testing | JUnit, Mockito, Testcontainers | Unit tests, and integration tests against a real PostgreSQL database |
| Monitoring | Spring Boot Actuator | Application health checks |
| Build | Maven | Dependency management and builds |
| Local environment | Docker Compose | Runs PostgreSQL and Keycloak locally |

Some of these choices are explained in the architecture decision records [architecture decision records](https://github.com/va4815/stockflow-docs/blob/main/architecture/decisions/ADR-overview.md).

## Project Structure

The code is organised by business module first, then by technical layer. Each module keeps its own controllers, services, repositories and entities together.

```text
src
├── main
│   ├── java/com/va4815/stockflow
│   │   ├── config                  # Security, Flyway and request tracing
│   │   ├── exception               # Shared error handling and error codes
│   │   └── module
│   │       └── authentication      # Users, roles and permissions
│   │           ├── controller      # REST endpoints
│   │           ├── service         # Business logic
│   │           ├── repository      # Data access
│   │           └── entity          # JPA entities
│   └── resources
│       ├── application.yaml        # Application configuration
│       └── db/migration
│           └── schema_authentication   # Flyway scripts for this module
└── test                            # Tests, following the same package structure
```

The product, inventory and order modules will follow the same structure, each with its own package and migration folder.

## Getting Started

### `Local Development`

### Prerequisites

- Java 21
- Maven
- Docker with Docker Compose

### Start PostgreSQL and Keycloak

The Docker setup is in the [`stockflow-resources`](https://github.com/va4815/stockflow-resources) repository.

```bash
git clone https://github.com/va4815/stockflow-resources.git
cd stockflow-resources/docker
cp .env.example .env.local    # set your own password
./start.sh local
```

| Service | Address |
|:---|:---|
| PostgreSQL | `localhost:5432` |
| Keycloak | http://localhost:8081 |

### Run the backend

In a separate folder:

```bash
git clone https://github.com/va4815/stockflow-backend.git
cd stockflow-backend
cp .env.example .env          # use the same database credentials as step 1
mvn spring-boot:run
```

Flyway creates the database schemas and tables on startup. To check that the application is running, open http://localhost:8080/actuator/health.


## Testing

I follow Test-Driven Development (TDD) and define the expected behaviours for each test cases first, then write the implementation.

| Layer | Approach | Tools |
|:---|:---|:---|
| Controller | Test HTTP requests and responses without starting the full application | `@WebMvcTest`, MockMvc |
| Service | Test business logic with mocked dependencies | JUnit, Mockito |
| Repository | Test queries against a real PostgreSQL database | `@DataJpaTest`, Testcontainers |

Repository tests use a temporary PostgreSQL container instead of an in-memory database, so they run against the same database technology as the application.

The test structure is in place for the authentication module, and test cases are being added with each feature.

### Run the tests

Docker must be running, and PostgreSQL must be started as described in [Getting Started](#getting-started).

```bash
mvn test
```

## Author and Copyright

Created by **Vincent** ([va4815](https://github.com/va4815)), a software engineer focused on Java backend development.

Copyright © 2026 Vincent. All rights reserved.

This repository is public for portfolio and evaluation purposes. You are welcome to read the code and run it locally to evaluate it. For any other use, please ask for permission.