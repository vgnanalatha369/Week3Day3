# Hospital Patient Management System

Spring Boot 3 / Java 17 / Spring Data JPA / MySQL

- Database: `hospital_management` (auto-created)
- Table: `patients`
- Entity: `Patient`, fields: patientId (auto), patientName, age, gender, phoneNumber, disease, doctorName, admissionDate
- Port: 8085

## Run

1. Install Java 17+, Maven and MySQL.
2. Edit `src/main/resources/application.properties` (MySQL username/password).
3. `mvn spring-boot:run`, or import the folder as a Maven project in IntelliJ / Eclipse / STS and run `HospitalmanagementApplication`.

## CRUD endpoints

| Method | Endpoint | Operation |
|---|---|---|
| POST | `/api/patients` | Create (returns 201) |
| GET | `/api/patients` | Get all |
| GET | `/api/patients/{id}` | Get by ID |
| PUT | `/api/patients/{id}` | Update (full) |
| DELETE | `/api/patients/{id}` | Delete |

## Additional endpoints

| Method | Endpoint | Operation |
|---|---|---|
| GET | `/api/patients/doctor/{doctorName}` | Search patients by doctor name |
| GET | `/api/patients/disease/{disease}` | Patients by disease |
| GET | `/api/patients/senior?above=60` | Patients above 60 years (default 60) |
| PUT | `/api/patients/{id}/admission` | Update admission details. Body: {"admissionDate":"2026-12-05","doctorName":"Dr. Ravi","disease":"Fever"} (doctorName and disease optional) |

## Notes

- Validation errors return 400 with a field-wise message map; unknown IDs return 404 with a clear message.


## Sample request

```
POST http://localhost:8085/api/patients
Content-Type: application/json

{"patientName":"Suresh Babu","age":67,"gender":"Male","phoneNumber":"9123456780","disease":"Diabetes","doctorName":"Dr. Meena","admissionDate":"2026-12-01"}
```
