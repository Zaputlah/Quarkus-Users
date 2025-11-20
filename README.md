# Quarkus Users (simple example)

**What this sample includes**

- Quarkus REST endpoints for User entity (GET /users, POST /users, GET /users/{id})
- PanacheEntity-based `User` entity
- Email uniqueness check (no duplicate emails)
- PostgreSQL datasource configuration template

**How to run**

1. Install Java 11+ and Maven.
2. Configure PostgreSQL and create a database (e.g. `quarkus_users_db`).
3. Edit `src/main/resources/application.properties` or set environment variables:
   - `QUARKUS_DATASOURCE_USERNAME`
   - `QUARKUS_DATASOURCE_PASSWORD`
   - `QUARKUS_DATASOURCE_JDBC_URL`
4. Run in dev mode:
   ```
   mvn quarkus:dev
   ```
5. Build:
   ```
   mvn package
   java -jar target/quarkus-app/quarkus-run.jar
   ```

**Test the API**

- List users:
  ```
  curl http://localhost:8080/users
  ```
- Create user:
  ```
  curl -X POST -H "Content-Type: application/json" -d '{"name":"Reza","email":"reza@example.com"}' http://localhost:8080/users
  ```
- Get by id:
  ```
  curl http://localhost:8080/users/1
  ```
  Swagger:
  http://localhost:8080/swagger-ui/
