# 06 – Book Catalog (PostgreSQL + JPA)

**Difficulty:** ⭐⭐ Medium  
**Focus:** Same API as 05, but with JPA and PostgreSQL.

## What you learn

- **JPA Entity**: @Entity, @Table, @Id, @GeneratedValue, @Column.
- **JpaRepository**: built-in CRUD, no SQL for simple operations.
- **DTO vs Entity**: API uses DTOs; service converts to/from entities.
- **application.properties**: datasource URL, user, password, and `spring.jpa.hibernate.ddl-auto=update` to create/update tables.

## Prerequisites

- PostgreSQL running locally (or change URL in `application.properties`).
- Create a database, e.g.: `CREATE DATABASE baby_books;`

## How to run

1. Update `src/main/resources/application.properties` with your DB credentials.
2. Run: `mvn spring-boot:run`
3. Use the same endpoints as project 05; data is persisted in PostgreSQL.

## Why this project

You add one thing only—persistence—while keeping the same Controller/Service structure. This is how you integrate a real database in Spring.
