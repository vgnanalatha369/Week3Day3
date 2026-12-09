# Vehicle Service Management System

Spring Boot 3 / Java 17 / Spring Data JPA / MySQL

- Database: `vehicle_service` (auto-created)
- Table: `service_records`
- Entity: `ServiceRecord`, fields: serviceId (auto), ownerName, vehicleNumber, vehicleModel, serviceType, serviceCost, serviceDate, serviceStatus
- Port: 8088

## Run

1. Install Java 17+, Maven and MySQL.
2. Edit `src/main/resources/application.properties` (MySQL username/password).
3. `mvn spring-boot:run`, or import the folder as a Maven project in IntelliJ / Eclipse / STS and run `VehicleserviceApplication`.

## CRUD endpoints

| Method | Endpoint | Operation |
|---|---|---|
| POST | `/api/services` | Create (returns 201) |
| GET | `/api/services` | Get all |
| GET | `/api/services/{id}` | Get by ID |
| PUT | `/api/services/{id}` | Update (full) |
| DELETE | `/api/services/{id}` | Delete |

## Additional endpoints

| Method | Endpoint | Operation |
|---|---|---|
| GET | `/api/services/vehicle/{vehicleNumber}` | Search service records by vehicle number |
| GET | `/api/services/status/{serviceStatus}` | Services by status (PENDING / COMPLETED) |
| GET | `/api/services/expensive?above=5000` | Services costing more than 5000 (default 5000) |
| PUT | `/api/services/{id}/complete` | Change status from PENDING to COMPLETED |

## Notes

- Validation errors return 400 with a field-wise message map; unknown IDs return 404 with a clear message.
- serviceStatus defaults to PENDING when not provided.
- Completing a service that is not PENDING returns 400.

## Sample request

```
POST http://localhost:8088/api/services
Content-Type: application/json

{"ownerName":"Arjun","vehicleNumber":"TS09AB1234","vehicleModel":"Honda City","serviceType":"General Service","serviceCost":6500.0,"serviceDate":"2026-12-08"}
```
