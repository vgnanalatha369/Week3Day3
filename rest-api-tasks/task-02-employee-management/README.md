# Employee Management System

Spring Boot 3 / Java 17 / Spring Data JPA / MySQL

- Database: `employee_management` (auto-created)
- Table: `employees`
- Entity: `Employee`, fields: employeeId (auto), employeeName, email, department, designation, salary, joiningDate
- Port: 8082

## Run

1. Install Java 17+, Maven and MySQL.
2. Edit `src/main/resources/application.properties` (MySQL username/password).
3. `mvn spring-boot:run`, or import the folder as a Maven project in IntelliJ / Eclipse / STS and run `EmployeemanagementApplication`.

## CRUD endpoints

| Method | Endpoint | Operation |
|---|---|---|
| POST | `/api/employees` | Create (returns 201) |
| GET | `/api/employees` | Get all |
| GET | `/api/employees/{id}` | Get by ID |
| PUT | `/api/employees/{id}` | Update (full) |
| DELETE | `/api/employees/{id}` | Delete |

## Additional endpoints

| Method | Endpoint | Operation |
|---|---|---|
| GET | `/api/employees/department/{department}` | Search employees by department |
| GET | `/api/employees/high-salary?above=50000` | Employees earning more than 50000 (default 50000) |
| PUT | `/api/employees/{id}/salary` | Update salary. Body: {"salary": 70000} |

## Notes

- Validation errors return 400 with a field-wise message map; unknown IDs return 404 with a clear message.
- Duplicate email returns 409 Conflict.

## Sample request

```
POST http://localhost:8082/api/employees
Content-Type: application/json

{"employeeName":"Anita Rao","email":"anita@company.com","department":"IT","designation":"Developer","salary":65000,"joiningDate":"2024-06-15"}
```
