# Online Course Management System

Spring Boot 3 / Java 17 / Spring Data JPA / MySQL

- Database: `course_management` (auto-created)
- Table: `courses`
- Entity: `Course`, fields: courseId (auto), courseName, courseDescription, duration, fee, trainerName, courseMode
- Port: 8086

## Run

1. Install Java 17+, Maven and MySQL.
2. Edit `src/main/resources/application.properties` (MySQL username/password).
3. `mvn spring-boot:run`, or import the folder as a Maven project in IntelliJ / Eclipse / STS and run `CoursemanagementApplication`.

## CRUD endpoints

| Method | Endpoint | Operation |
|---|---|---|
| POST | `/api/courses` | Create (returns 201) |
| GET | `/api/courses` | Get all |
| GET | `/api/courses/{id}` | Get by ID |
| PUT | `/api/courses/{id}` | Update (full) |
| DELETE | `/api/courses/{id}` | Delete |

## Additional endpoints

| Method | Endpoint | Operation |
|---|---|---|
| GET | `/api/courses/trainer/{trainerName}` | Courses by trainer name |
| GET | `/api/courses/mode/{courseMode}` | Filter by ONLINE or OFFLINE |
| GET | `/api/courses/affordable?below=10000` | Courses with fee below 10000 (default 10000) |
| PUT | `/api/courses/{id}/fee-duration` | Update fee and duration. Body: {"fee": 9500, "duration": 10} |

## Notes

- Validation errors return 400 with a field-wise message map; unknown IDs return 404 with a clear message.
- duration is stored as a number of weeks.
- courseMode must be ONLINE or OFFLINE (case-insensitive).

## Sample request

```
POST http://localhost:8086/api/courses
Content-Type: application/json

{"courseName":"Full Stack Java","courseDescription":"Spring Boot and React","duration":12,"fee":8999.0,"trainerName":"Kiran","courseMode":"ONLINE"}
```
