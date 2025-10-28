# LoginLogoutProject (Spring Boot)

## Description
Simple Spring Boot web application demonstrating login and logout with session management.
Uses H2 in-memory database with a default user:
- email: admin@example.com
- password: admin123

## How to run
1. Install Java 17+ and Maven.
2. From project root:
   mvn spring-boot:run
3. Open http://localhost:8080/login

H2 console: http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:login_db
