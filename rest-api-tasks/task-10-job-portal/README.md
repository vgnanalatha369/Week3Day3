# Job Application Management System

Spring Boot 3 / Java 17 / Spring Data JPA / MySQL

- Database: `job_portal` (auto-created)
- Table: `job_applications`
- Entity: `JobApplication`, fields: applicationId (auto), candidateName, email, phoneNumber, jobRole, qualification, experience, applicationStatus
- Port: 8090

## Run

1. Install Java 17+, Maven and MySQL.
2. Edit `src/main/resources/application.properties` (MySQL username/password).
3. `mvn spring-boot:run`, or import the folder as a Maven project in IntelliJ / Eclipse / STS and run `JobportalApplication`.

## CRUD endpoints

| Method | Endpoint | Operation |
|---|---|---|
| POST | `/api/applications` | Create (returns 201) |
| GET | `/api/applications` | Get all |
| GET | `/api/applications/{id}` | Get by ID |
| PUT | `/api/applications/{id}` | Update (full) |
| DELETE | `/api/applications/{id}` | Delete |

## Additional endpoints

| Method | Endpoint | Operation |
|---|---|---|
| GET | `/api/applications/role/{jobRole}` | Applications by job role |
| GET | `/api/applications/qualification/{qualification}` | Applications by qualification |
| GET | `/api/applications/experienced?above=2` | Candidates with more than 2 years of experience (default 2) |
| PUT | `/api/applications/{id}/status` | Update status. Body: {"applicationStatus":"SHORTLISTED"} (SHORTLISTED, REJECTED or SELECTED) |

## Notes

- Validation errors return 400 with a field-wise message map; unknown IDs return 404 with a clear message.
- applicationStatus defaults to SUBMITTED when not provided.

## Sample request

```
POST http://localhost:8090/api/applications
Content-Type: application/json

{"candidateName":"Sneha","email":"sneha@mail.com","phoneNumber":"9090909090","jobRole":"Java Developer","qualification":"B.Tech","experience":3.5}
```
