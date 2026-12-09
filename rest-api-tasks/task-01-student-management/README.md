# Student Management System

Spring Boot 3 / Java 17 / Spring Data JPA / MySQL

- Database: `student_management` (auto-created)
- Table: `students`
- Entity: `Student`, fields: studentId (auto), studentName, email, department, semester, phoneNumber, percentage
- Port: 8081

## Run

1. Install Java 17+, Maven and MySQL.
2. Edit `src/main/resources/application.properties` (MySQL username/password).
3. `mvn spring-boot:run`, or import the folder as a Maven project in IntelliJ / Eclipse / STS and run `StudentmanagementApplication`.

## CRUD endpoints

| Method | Endpoint | Operation |
|---|---|---|
| POST | `/api/students` | Create (returns 201) |
| GET | `/api/students` | Get all |
| GET | `/api/students/{id}` | Get by ID |
| PUT | `/api/students/{id}` | Update (full) |
| DELETE | `/api/students/{id}` | Delete |

## Additional endpoints

| Method | Endpoint | Operation |
|---|---|---|
| GET | `/api/students/department/{department}` | Search students by department |
| GET | `/api/students/top-performers?above=75` | Students with percentage greater than 75 (default 75) |

## Notes

- Validation errors return 400 with a field-wise message map; unknown IDs return 404 with a clear message.
- Duplicate email returns 409 Conflict.
- Unknown student ID returns 404 with message "Student not found with id: X".

## Sample request

```
POST http://localhost:8081/api/students
Content-Type: application/json

{"studentName":"Ravi Kumar","email":"ravi@college.edu","department":"CSE","semester":5,"phoneNumber":"9876543210","percentage":82.5}
```
