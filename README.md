# Sales Order Management System

## Table of Contents

1. [Project Overview](#project-overview)
2. [Architecture & Design Patterns](#architecture--design-patterns)
3. [Security, Concurrency, Scalability, Monitoring](#security-concurrency-scalability-monitoring)
4. [Setup Instructions](#setup-instructions)
5. [Database Setup & Migration](#database-setup--migration)
6. [Running the Application](#running-the-application)
7. [API Documentation](#api-documentation)
8. [Postman Collection](#postman-collection)
9. [Docker Setup](#docker-setup)
10. [CI/CD](#cicd)
11. [Environment Configurations](#environment-configurations)
12. [Testing](#testing)

---

## Project Overview

The **Sales Order Management System** allows users to create and manage sales orders along with purchased items. It validates catalog items and calculates subtotal, VAT, and total for each order.

**Features:**

* Create, update, and fetch sales orders
* Catalog management
* Role-based access control (Admin/User)
* REST APIs with DTOs for request/response mapping
* Unit and integration testing

---

## Architecture & Design Patterns

**Layered Architecture:**

```
Client (Postman / Angular)
        |
    Controller Layer (REST API)
        |
    Service Layer (Business Logic)
        |
    Repository Layer (JPA)
        |
      Database (PostgreSQL / H2)
```

**Patterns Used:**

* **Repository Pattern:** Spring Data JPA repositories handle DB operations
* **Service Layer Pattern:** Isolates business logic from controllers
* **DTO Pattern:** Request and response objects decouple entities from API
* **Security Pattern:** JWT + Role-based access for POST/PUT operations
* **Transactional Pattern:** Ensures atomic operations when creating sales orders

---

## Security, Concurrency, Scalability, Monitoring

* **Security:** Spring Security with JWT, CSRF disabled for REST API, role-based authorization (ADMIN for POST/PUT).
* **Concurrency:** Service layer methods are thread-safe; DB transactions ensure data consistency.
* **Scalability:** Horizontally scalable via Docker containers; stateless REST APIs support load balancing.
* **Monitoring:** Spring Actuator endpoints available (optional), logs for tracking errors and transactions.

---

## Setup Instructions

### 1. Clone the Repository

```bash
git clone <repository_url>
cd sales-order-management
```

### 2. Build the Project

```bash
mvn clean install
```

### 3. Running the Application

```bash
mvn spring-boot:run
```

* Default URL: `http://localhost:8080`

---

## Database Setup & Migration

### Development / Testing (H2 / PostgreSQL)

* Use `application-test.properties` for H2 or `application-dev.properties` for PostgreSQL
* Spring JPA auto-creates tables (`spring.jpa.hibernate.ddl-auto=update`)

### Production

* Configure PostgreSQL in `application-prod.properties`
* Use **Flyway migrations**:

```bash
mvn flyway:migrate
```

---

## API Documentation

* **Swagger UI:** `http://localhost:8080/swagger-ui/index.html`
* **OpenAPI JSON:** `http://localhost:8080/v3/api-docs`
* Example to download OpenAPI spec:

```bash
curl http://localhost:8080/v3/api-docs -o target/openapi.json
```

---

## Postman Collection

* Postman collection is available in `postman/` folder
* Covers:

  * `/salesorders` endpoints
  * `/catalogitems` endpoints
* Includes sample requests and headers (JWT for Admin operations)

---

## Docker Setup

**Dockerfile:** Builds Spring Boot application container
**docker-compose.yml:** Runs app + PostgreSQL

```bash
# Build Docker image
docker build -t sales-order-app .

# Run with docker-compose
docker-compose up
```

---

## CI/CD

* GitHub Actions workflow (`ci-cd.yml`) automatically builds and tests the project on push/pull request to `main` branch.
* Steps:

  1. Checkout code
  2. Setup JDK 17
  3. Build with Maven
  4. Run unit & integration tests
* For production, add deployment steps (e.g., Docker push, Kubernetes deployment)

---

## Environment Configurations

| Environment | Properties File               | DB URL                                    |
| ----------- | ----------------------------- | ----------------------------------------- |
| Development | `application-dev.properties`  | `jdbc:postgresql://localhost:5432/devdb`  |
| Testing     | `application-test.properties` | `jdbc:h2:mem:testdb`                      |
| Production  | `application-prod.properties` | `jdbc:postgresql://prod-host:5432/proddb` |

---

## Testing

* **Unit Tests:** Service and repository layers
* **Integration Tests:** Controller APIs via `MockMvc`
* Run all tests:

```bash
mvn test
```
