# MDMS – Backend

The backend of **MDMS (Meter Data Management System)** provides the REST APIs and business logic used by the React frontend.

It manages authentication, role-based access, users, zones, customers, meters, meter readings, consumption, billing, payments, alerts and notifications. Application data is stored in PostgreSQL.

## Tech Stack

- Java
- Spring Boot
- Spring Web (REST APIs)
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven (if this repository was created with Maven)

## Main Responsibilities

- Provide REST APIs for the React frontend.
- Authenticate users and enforce role-based access.
- Apply data-access rules for Consumer, Zone Admin and Enterprise Admin.
- Manage zones, customers, meters and meter readings.
- Handle consumption, bill calculation and payment records.
- Manage alerts, notifications and audit activity.

## Project Structure

The backend follows a layered Spring Boot structure. The package names below are a suggested organisation; adjust them to match the actual packages in this repository.

```text
src/
└── main/
    ├── java/com/mdms/
    │   ├── config/          # Application and CORS configuration
    │   ├── controller/     # REST API endpoints
    │   ├── dto/             # Request and response objects
    │   ├── entity/          # JPA entities mapped to database tables
    │   ├── exception/       # Global and custom exception handling
    │   ├── repository/      # Spring Data JPA repositories
    │   ├── security/        # Authentication and authorization
    │   ├── service/         # Business logic
    │   └── MdmsApplication.java
    └── resources/
        └── application.properties
```

## Getting Started

Make sure PostgreSQL is running and the database connection settings are configured in `application.properties` or environment variables.

For a Maven project:

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

## API

The backend exposes REST endpoints consumed by the MDMS React frontend. API routes, request/response formats and authentication requirements should be documented alongside the relevant controllers or in the API documentation.

## Database

**PostgreSQL** is the primary database. Spring Data JPA and Hibernate handle object-relational mapping between Java entities and database tables.

---

MDMS – Meter Data Management System
