# Springboot Multi-Module Samples

This workspace contains several Spring Boot example projects demonstrating various features such as exception handling, JPA, REST APIs, security, and more.

## Projects

- `exceptionhandling/` - Example showing exception handling patterns in Spring Boot.
- `expensestrcker/` - Expense tracker application with persistence and security.
- `jpa/` - JPA/Hibernate data access examples.
- `Restapi/` - REST API sample project.
- `Springjava/` - General Spring Boot project.
- `webapplication/` - Web application example with templates.

## Quick Start

Each project is a standalone Maven project. To build and run a project:

```sh
cd <project-folder>
./mvnw clean package
./mvnw spring-boot:run
```

Example:

```sh
cd exceptionhandling
./mvnw spring-boot:run
```

## Git

This repository is initialized as a Git repository.

```sh
git status
git add .
git commit -m "Initial import"
git push -u origin main
```

## Notes

- Update `application.properties` files under each project as needed.
- Ensure you do not commit any secrets (API keys, passwords) into the repository.
