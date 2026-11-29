# Spring Boot REST API Example

[![Java CI with Maven](https://github.com/hendisantika/springboot-rest-api-example/actions/workflows/maven.yml/badge.svg)](https://github.com/hendisantika/springboot-rest-api-example/actions/workflows/maven.yml)
![Java](https://img.shields.io/badge/Java-25-orange?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2.0-6DB33F?logo=springboot)
![Dependabot](https://img.shields.io/badge/Dependabot-enabled-025E8C?logo=dependabot)

A multi-module Spring Boot REST API project demonstrating modern Java development practices.

## Technology Stack

- **Java 25**
- **Spring Boot 4.2.0**
- **Spring Security 7.x**
- **Spring Data JPA**
- **Hibernate 7.x**
- **Jackson 3**
- **H2 Database** (for development/testing)
- **Flyway** (database migrations)
- **SpringDoc OpenAPI 3.2.1** (API documentation)
- **Lombok**
- **JUnit 5** (testing)
- **Mockito** (mocking)

## Project Structure

This is a multi-module Maven project with the following modules:

```
springboot-rest-api-example/
├── hendisantika-parent/     # Parent module with common configuration
├── hendisantika-api/        # REST API module with controllers, models, repositories
└── hendisantika-auth/       # Authentication and user management module
```

### hendisantika-api Module

Main REST API module containing:

- **Models**: Person, Ensemble, Event, Venue, Audition, Skill
- **Repositories**: JPA repositories for data access
- **Services**: Business logic layer
- **Controllers**: REST endpoints
- **Config**: Security and Swagger/OpenAPI configuration

### hendisantika-auth Module

Authentication module containing:

- **User management**
- **Registration with email confirmation**
- **Spring Security configuration**

## Features

- RESTful API design
- Database migration management with Flyway
- API documentation with OpenAPI/Swagger UI
- Spring Security integration
- JPA entity relationships (One-to-Many, Many-to-Many)
- Pagination support for REST endpoints
- Unit and integration testing

## Getting Started

### Prerequisites

- Java 25 (e.g. [Eclipse Temurin 25](https://adoptium.net/))
- Maven 3.9+

### Build

```bash
mvn clean install
```

### Run Tests

```bash
mvn test

# or a single module
mvn -B verify --file hendisantika-api/pom.xml
```

### Run Application

```bash
# Run the API module
cd hendisantika-api
mvn spring-boot:run

# Or run the Auth module
cd hendisantika-auth
mvn spring-boot:run
```

### API Documentation

After starting the application, access the Swagger UI at:

- http://localhost:8080/swagger-ui.html

OpenAPI JSON specification:

- http://localhost:8080/v3/api-docs

## Configuration

Application properties can be configured in:

- `hendisantika-api/src/main/resources/application.yml`
- `hendisantika-auth/src/main/resources/application.yml`

## Database

The project uses H2 in-memory database by default. Database schema is managed by Flyway migrations located in:

- `hendisantika-api/src/main/resources/db/migration/`
- `hendisantika-auth/src/main/resources/db/migration/`

Access H2 console at: http://localhost:8080/h2-console

## Docker Support

The API module ships a Dockerfile based on `eclipse-temurin:25-jre` in `hendisantika-api/docker/`:

```bash
mvn -B package --file hendisantika-api/pom.xml
cp hendisantika-api/target/hendisantika-api-0.0.1-SNAPSHOT.jar hendisantika-api/docker/
docker build -t hendisantika/hendisantika-api hendisantika-api/docker
docker run -p 8080:8080 hendisantika/hendisantika-api
```

## Continuous Integration

GitHub Actions (`.github/workflows/maven.yml`) runs on every push / pull request to `master`:

- Builds and tests each module (`hendisantika-parent`, `hendisantika-api`, `hendisantika-auth`) in a matrix on **JDK 25 (Temurin)**
- Caches Maven dependencies
- Submits the Maven dependency graph to GitHub on pushes to `master`

## Dependency Management

Dependabot (`.github/dependabot.yml`) keeps dependencies up to date:

| Ecosystem      | Scope                          | Schedule              | Grouping                                                        |
|----------------|--------------------------------|-----------------------|-----------------------------------------------------------------|
| Maven          | all three modules              | daily, 05:00 WIB      | `spring-boot`, `springdoc`, `maven-plugins`, `minor-and-patch` |
| GitHub Actions | workflows                      | weekly (Monday)       | all actions in one PR                                           |
| Docker         | `hendisantika-api/docker`      | weekly (Monday)       | -                                                               |

PRs are labelled (`dependencies`, `java`, `github_actions`, `docker`) and use conventional commit prefixes (`build(deps)`, `ci(deps)`, `build(docker)`).

## Author

**Hendi Santika**

- Email: hendisantika@gmail.com
- Telegram: @hendisantika34

## License

This project is open source.

## Recent Updates

- Upgraded to **JDK 25** (Maven, CI and Docker image)
- Upgraded to **Spring Boot 4.2.0** (Spring Framework 7, Spring Security 7, Hibernate 7, Jackson 3)
- Upgraded to SpringDoc OpenAPI 3.2.1
- Switched to `spring-boot-starter-flyway` and `spring-boot-starter-data-jpa-test` (Boot 4 modularization)
- GitHub Actions matrix build per module & enhanced Dependabot configuration
- Upgraded to Spring Boot 3.5.7
- Migrated to Jakarta EE 9+ namespace
- Updated to Spring Security 6.x
- Replaced Springfox Swagger with SpringDoc OpenAPI
- Upgraded to JUnit 5
- Hibernate 6.x with identity generation strategy
- Updated all repositories to use JpaRepository
