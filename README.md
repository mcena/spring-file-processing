# spring-file-processing

Simple file processing application using Spring Boot and PostgreSQL.

```
# PostgreSQL configurations
spring.datasource.url=jdbc:postgresql://localhost:5432/database_name
spring.datasource.username=
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
```

## Prerequisites
- Java 17 or higher
- PostgreSQL 12 or higher
- Gradle build tool

## Setup
1. Clone the repository
2. Configure PostgreSQL database settings in `application.properties`
3. Build the project: `./gradlew build`
4. Run the application: `./gradlew bootRun`