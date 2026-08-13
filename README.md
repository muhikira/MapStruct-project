mapStruct — MapStruct HRMS demo

Overview

This is a small demo Spring Boot application that showcases MapStruct mappers used to convert between domain objects and DTOs in a simple HRMS-style domain (Employee, Department, Company, LeaveRequest, etc.). It uses Spring Data JPA and an H2 in-memory database for easy local testing.

Key points
- MapStruct mappers live under src/main/java/com/muhikira/mapstruct/hrms/mapper
- Domain models are in src/main/java/com/muhikira/mapstruct/hrms/domain
- DTOs used by the API are in src/main/java/com/muhikira/mapstruct/hrms/dto
- Repositories: EmployeeRepository and DepartmentRepository
- Controller: UserController exposes simple REST endpoints for demonstration

Run (local, Windows)
- Build: .\mvnw.cmd -DskipTests package
- Run with Maven wrapper: .\mvnw.cmd spring-boot:run
- Or run packaged jar: java -jar target\mapStruct-0.0.1-SNAPSHOT.jar

Configuration
- The app uses H2 in-memory DB by default. See src/main/resources/application.properties
  - JDBC URL: jdbc:h2:mem:testdb
  - Hibernate auto DDL: create-drop
  - H2 console: /h2-console (enabled in application.properties)
- To change port, edit application.properties (server.port) or pass --server.port=8081 on the java -jar command line.

API Endpoints
- GET /api/users                — list employees
- GET /api/users/{id}           — get employee by id
- GET /api/users/{id}/department — get an employee's department
- POST /api/users               — create from EmployeeCreateRequest (partial fields)
- POST /api/users/full          — create/update using full EmployeeDto (all fields)

Examples (curl)
- List: curl http://localhost:8081/api/users
- Create full employee:
  curl -X POST -H "Content-Type: application/json" \
    -d '{"firstName":"Alan","lastName":"Turing","dateOfBirth":"1912-06-23","gender":"M","email":"alan@hrms.io","phone":"+441234567890","address":{"street":"1 Computing Rd","city":"Cambridge","state":"England","zipCode":"CB2 1TN","country":"UK"},"department":{"id":1},"salary":123456.78,"status":"ACTIVE","hireDate":"2026-08-13"}' \
    http://localhost:8081/api/users/full

Notes
- The app seeds a sample Department + Employee on startup for convenience.
- Tests in src/test use the original in-memory controller constructor; the controller contains a fallback to operate without repositories for those tests.
- H2 console is accessible only from the machine running the app (localhost).

License & authorship
- Small demo code. Modify as needed.
